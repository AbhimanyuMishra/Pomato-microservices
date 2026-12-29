package com.pomato.orderservice.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record OrderItemsRequest(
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
