package com.pomato.cart.dto.response;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CartAppliedCouponsResponse(
            UUID cartCouponId,
        UUID cartId,
        UUID couponId,
        BigDecimal discountAmount,
        Instant appliedAt
        ) {}
