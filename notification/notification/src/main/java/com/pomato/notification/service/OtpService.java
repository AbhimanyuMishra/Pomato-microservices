package com.pomato.notification.service;




import com.pomato.notification.entity.OtpData;
import com.pomato.notification.enums.OtpChannel;
import com.pomato.notification.enums.OtpPurpose;
import com.pomato.notification.enums.OtpVerificationResult;
import com.pomato.notification.repository.OtpRedisRepository;
import com.pomato.notification.utils.OtpHashUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.time.Instant;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpGenerationService otpGenerationService;
    private final OtpHashUtil otpHashUtil;
    private final OtpRedisRepository otpRedisRepository;

    @Value("${pomato.otp.expiry:300}")
    private long otpExpirySeconds;

    @Value("${pomato.otp.max-attempts:5}")
    private int maxAttempts;

    public String generateAndStoreOtp(
            String destination,
            OtpChannel channel,
            OtpPurpose purpose
    ) {

        validateConfiguration();

        String normalizedDestination =
                normalizeDestination(destination, channel);

        // 1. Generate raw OTP
        String otp = otpGenerationService.generateOtp();

        // 2. Generate HMAC hash
        String otpHash = otpHashUtil.hashOtp(
                normalizedDestination,
                channel,
                purpose,
                otp
        );

        // 3. Create OTP metadata
        Instant now = Instant.now();

        OtpData otpData = new OtpData(
                otpHash,
                0,
                now,
                now.plusSeconds(otpExpirySeconds)
        );

        // 4. Construct Redis key
        String redisKey = buildRedisKey(
                normalizedDestination,
                channel,
                purpose
        );

        // 5. Store in Redis
        otpRedisRepository.saveOtp(
                redisKey,
                otpData,
                Duration.ofSeconds(otpExpirySeconds)
        );

        // 6. Return raw OTP for notification delivery
        return otp;
    }

    public OtpVerificationResult verifyOtp(
            String destination,
            OtpChannel channel,
            OtpPurpose purpose,
            String submittedOtp
    ) {

        validateConfiguration();

        String normalizedDestination =
                normalizeDestination(destination, channel);

        if (submittedOtp == null ||
                !submittedOtp.matches("\\d{6}")) {

            return OtpVerificationResult.INVALID;
        }

        // 1. Hash submitted OTP
        String submittedHash = otpHashUtil.hashOtp(
                normalizedDestination,
                channel,
                purpose,
                submittedOtp
        );

        // 2. Construct Redis key
        String redisKey = buildRedisKey(
                normalizedDestination,
                channel,
                purpose
        );

        // 3. Verify atomically inside Redis
        return otpRedisRepository.verifyOtp(
                redisKey,
                submittedHash,
                maxAttempts
        );
    }

    private String buildRedisKey(
            String destination,
            OtpChannel channel,
            OtpPurpose purpose
    ) {

        return "pomato:otp:"
                + channel.name()
                + ":"
                + purpose.name()
                + ":"
                + hashDestination(destination);
    }

    private String hashDestination(String destination) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    destination.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException exception) {

            throw new IllegalStateException(
                    "SHA-256 algorithm unavailable",
                    exception
            );
        }
    }

    private String normalizeDestination(
            String destination,
            OtpChannel channel
    ) {

        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException(
                    "Destination cannot be empty"
            );
        }

        String normalized = destination.trim();

        return switch (channel) {

            case EMAIL -> normalized.toLowerCase();

            case PHONE -> normalized;

        };
    }

    private void validateConfiguration() {

        if (otpExpirySeconds <= 0) {
            throw new IllegalStateException(
                    "OTP expiry must be greater than zero"
            );
        }

        if (maxAttempts <= 0) {
            throw new IllegalStateException(
                    "OTP max attempts must be greater than zero"
            );
        }
    }
}
