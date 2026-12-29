package com.pomato.catalog.dto.response;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record ItemVariantsResponse(
            UUID variantId,
        UUID itemId,
        String variantName,
        BigDecimal additionalPrice,
        Boolean isAvailable,
        Instant createdAt
        ) {}
