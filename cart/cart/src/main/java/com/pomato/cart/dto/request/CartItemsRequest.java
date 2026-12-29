package com.pomato.cart.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record CartItemsRequest(
            UUID cartId,
        UUID itemId,
        UUID variantId,
        String itemNameSnapshot,
        Integer quantity,
        BigDecimal unitPriceSnapshot,
        BigDecimal totalPrice,
        String specialInstructions
        ) {}
