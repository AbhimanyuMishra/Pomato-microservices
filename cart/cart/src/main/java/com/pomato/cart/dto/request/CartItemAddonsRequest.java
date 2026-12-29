package com.pomato.cart.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record CartItemAddonsRequest(
            UUID cartItemId,
        UUID addonId,
        String addonNameSnapshot,
        Integer quantity,
        BigDecimal priceSnapshot
        ) {}
