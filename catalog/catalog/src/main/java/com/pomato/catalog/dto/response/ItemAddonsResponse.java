package com.pomato.catalog.dto.response;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record ItemAddonsResponse(
            UUID addonId,
        UUID itemId,
        String addonName,
        String description,
        BigDecimal additionalPrice,
        Boolean isAvailable,
        Instant createdAt
        ) {}
