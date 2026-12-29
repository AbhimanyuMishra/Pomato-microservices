package com.pomato.catalog.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record ItemAddonsRequest(
            UUID itemId,
        String addonName,
        String description,
        BigDecimal additionalPrice,
        Boolean isAvailable
        ) {}
