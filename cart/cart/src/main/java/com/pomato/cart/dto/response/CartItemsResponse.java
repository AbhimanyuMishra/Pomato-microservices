package com.pomato.cart.dto.response;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CartItemsResponse(
            UUID cartItemId,
        UUID cartId,
        UUID itemId,
        UUID variantId,
        String itemNameSnapshot,
        Integer quantity,
        BigDecimal unitPriceSnapshot,
        BigDecimal totalPrice,
        String specialInstructions,
        Instant createdAt,
        Instant updatedAt
        ) {}
