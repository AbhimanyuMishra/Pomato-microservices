package com.pomato.orderservice.dto.request;
        import java.time.Instant;
import java.util.UUID;
        public record OrderIdempotencyRequest(
            UUID userId,
        String idempotencyKey,
        String requestHash,
        UUID orderId,
        Integer responseStatus,
        Instant expiresAt
        ) {}
