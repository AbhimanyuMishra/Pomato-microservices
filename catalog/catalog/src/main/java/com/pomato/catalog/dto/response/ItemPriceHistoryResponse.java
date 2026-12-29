package com.pomato.catalog.dto.response;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record ItemPriceHistoryResponse(
            UUID priceHistoryId,
        UUID itemId,
        UUID branchId,
        BigDecimal oldPrice,
        BigDecimal newPrice,
        String currency,
        UUID changedBy,
        Instant effectiveAt
        ) {}
