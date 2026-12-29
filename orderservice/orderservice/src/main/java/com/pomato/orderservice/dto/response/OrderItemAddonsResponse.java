package com.pomato.orderservice.dto.response;
        import java.math.BigDecimal;
import java.util.UUID;
        public record OrderItemAddonsResponse(
            UUID orderItemAddonId,
        UUID orderItemId,
        UUID addonId,
        String addonNameSnapshot,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
        ) {}
