package com.pomato.cart.dto.response;
        import java.math.BigDecimal;
import java.util.UUID;
        public record CartItemAddonsResponse(
            UUID cartItemAddonId,
        UUID cartItemId,
        UUID addonId,
        String addonNameSnapshot,
        Integer quantity,
        BigDecimal priceSnapshot
        ) {}
