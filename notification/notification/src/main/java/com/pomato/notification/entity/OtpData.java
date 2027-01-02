package com.pomato.notification.entity;

import java.time.Instant;

public record OtpData(

        String otpHash,

        int attempts,

        Instant createdAt,

        Instant expiresAt

) {
}