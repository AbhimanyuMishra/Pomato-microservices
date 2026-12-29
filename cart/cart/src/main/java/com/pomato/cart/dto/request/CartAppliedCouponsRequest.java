package com.pomato.cart.dto.request;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CartAppliedCouponsRequest(
            UUID cartId,
        UUID couponId,
        BigDecimal discountAmount,
        Instant appliedAt
        ) {}
