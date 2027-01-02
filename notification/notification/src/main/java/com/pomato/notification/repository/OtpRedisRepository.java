package com.pomato.notification.repository;

import com.pomato.notification.entity.OtpData;
import com.pomato.notification.enums.OtpVerificationResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class OtpRedisRepository {

    private final StringRedisTemplate redisTemplate;

    private static final String SAVE_OTP_SCRIPT = """
            redis.call('HSET', KEYS[1],
                'otpHash', ARGV[1],
                'attempts', ARGV[2],
                'createdAt', ARGV[3],
                'expiresAt', ARGV[4]
            )
            redis.call('EXPIRE', KEYS[1], ARGV[5])
            return 1
            """;

    private static final String VERIFY_OTP_SCRIPT = """
            if redis.call('EXISTS', KEYS[1]) == 0 then
                return 0
            end

            local attempts = tonumber(
                redis.call('HGET', KEYS[1], 'attempts') or '0'
            )

            local maxAttempts = tonumber(ARGV[2])

            if attempts >= maxAttempts then
                return -1
            end

            local storedHash = redis.call(
                'HGET', KEYS[1], 'otpHash'
            )

            if storedHash == ARGV[1] then
                redis.call('DEL', KEYS[1])
                return 1
            end

            local newAttempts = redis.call(
                'HINCRBY', KEYS[1], 'attempts', 1
            )

            if newAttempts >= maxAttempts then
                return -1
            end

            return 2
            """;

    private final DefaultRedisScript<Long> saveOtpScript =
            new DefaultRedisScript<>(SAVE_OTP_SCRIPT, Long.class);

    private final DefaultRedisScript<Long> verifyOtpScript =
            new DefaultRedisScript<>(VERIFY_OTP_SCRIPT, Long.class);

    public void saveOtp(String key, OtpData otpData, Duration ttl) {

        redisTemplate.execute(
                saveOtpScript,
                List.of(key),
                otpData.otpHash(),
                String.valueOf(otpData.attempts()),
                String.valueOf(otpData.createdAt().getEpochSecond()),
                String.valueOf(otpData.expiresAt().getEpochSecond()),
                String.valueOf(ttl.toSeconds())
        );
    }

    public OtpVerificationResult verifyOtp(
            String key,
            String submittedHash,
            int maxAttempts
    ) {

        Long result = redisTemplate.execute(
                verifyOtpScript,
                List.of(key),
                submittedHash,
                String.valueOf(maxAttempts)
        );

        if (result == null) {
            throw new IllegalStateException(
                    "Redis OTP verification returned no result"
            );
        }

        return switch (result.intValue()) {

            case 1 -> OtpVerificationResult.VERIFIED;

            case 2 -> OtpVerificationResult.INVALID;

            case 0 -> OtpVerificationResult.EXPIRED_OR_NOT_FOUND;

            case -1 -> OtpVerificationResult.TOO_MANY_ATTEMPTS;

            default -> throw new IllegalStateException(
                    "Unexpected OTP verification result: " + result
            );
        };
    }

    public void deleteOtp(String key) {
        redisTemplate.delete(key);
    }
}