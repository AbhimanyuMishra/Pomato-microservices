package com.pomato.orderservice.dto.response;
        import java.math.BigDecimal;
import java.util.UUID;
        public record OrderItemsResponse(
            UUID orderItemId,
        UUID orderId,
        UUID itemId,
        UUID variantId,
        String itemNameSnapshot,
        String variantNameSnapshot,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice,
        String specialInstructions
        ) {}
