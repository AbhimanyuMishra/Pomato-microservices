package com.pomato.notification.utils;

import com.pomato.notification.enums.OtpChannel;
import com.pomato.notification.enums.OtpPurpose;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

@Component
public class OtpHashUtil {

    private static final String ALGORITHM = "HmacSHA256";

    private final SecretKeySpec secretKey;

    public OtpHashUtil(
            @Value("${pomato.otp.hmac-secret}") String secret
    ) {

        byte[] keyBytes = Base64.getDecoder().decode(secret);

        if (keyBytes.length < 32) {
            throw new IllegalArgumentException(
                    "OTP HMAC secret must contain at least 32 bytes"
            );
        }

        this.secretKey = new SecretKeySpec(
                keyBytes,
                ALGORITHM
        );
    }

    public String hashOtp(
            String destination,
            OtpChannel channel,
            OtpPurpose purpose,
            String otp
    ) {

        try {

            Mac mac = Mac.getInstance(ALGORITHM);

            mac.init(secretKey);

            String payload = String.join(
                    ":",
                    channel.name(),
                    purpose.name(),
                    destination,
                    otp
            );

            byte[] hash = mac.doFinal(
                    payload.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(hash);

        } catch (GeneralSecurityException exception) {

            throw new IllegalStateException(
                    "Unable to generate OTP hash",
                    exception
            );
        }
    }
}