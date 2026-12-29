package com.pomato.orderservice.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record OrderItemAddonsRequest(
            UUID orderItemId,
        UUID addonId,
        String addonNameSnapshot,
        Integer quantity,
        BigDecimal unitPrice,
        BigDecimal totalPrice
        ) {}
