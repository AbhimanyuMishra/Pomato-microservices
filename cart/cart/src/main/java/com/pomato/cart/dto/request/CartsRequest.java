package com.pomato.cart.dto.request;
        import com.pomato.cart.enums.CartStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CartsRequest(
            UUID userId,
        UUID restaurantId,
        UUID branchId,
        CartStatus cartStatus,
        BigDecimal subtotalAmount,
        String currency,
        Instant expiresAt
        ) {}
