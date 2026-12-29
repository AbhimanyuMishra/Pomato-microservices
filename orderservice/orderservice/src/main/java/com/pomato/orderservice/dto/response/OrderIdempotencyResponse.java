package com.pomato.orderservice.dto.response;
        import java.time.Instant;
import java.util.UUID;
        public record OrderIdempotencyResponse(
            UUID idempotencyId,
        UUID userId,
        String idempotencyKey,
        String requestHash,
        UUID orderId,
        Integer responseStatus,
        Instant createdAt,
        Instant expiresAt
        ) {}
