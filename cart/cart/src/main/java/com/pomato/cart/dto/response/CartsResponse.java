package com.pomato.cart.dto.response;
        import com.pomato.cart.enums.CartStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CartsResponse(
            UUID cartId,
        UUID userId,
        UUID restaurantId,
        UUID branchId,
        CartStatus cartStatus,
        BigDecimal subtotalAmount,
        String currency,
        Instant expiresAt,
        Instant createdAt,
        Instant updatedAt,
        Long version
        ) {}
