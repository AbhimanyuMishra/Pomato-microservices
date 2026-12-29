package com.pomato.catalog.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record ItemVariantsRequest(
            UUID itemId,
        String variantName,
        BigDecimal additionalPrice,
        Boolean isAvailable
        ) {}
