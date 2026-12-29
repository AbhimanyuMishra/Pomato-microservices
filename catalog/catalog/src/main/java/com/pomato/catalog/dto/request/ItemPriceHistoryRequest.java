package com.pomato.catalog.dto.request;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record ItemPriceHistoryRequest(
            UUID itemId,
        UUID branchId,
        BigDecimal oldPrice,
        BigDecimal newPrice,
        String currency,
        UUID changedBy,
        Instant effectiveAt
        ) {}
