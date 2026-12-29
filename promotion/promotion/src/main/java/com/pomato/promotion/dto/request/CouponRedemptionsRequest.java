package com.pomato.promotion.dto.request;
        import com.pomato.promotion.enums.RedemptionStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record CouponRedemptionsRequest(
            UUID couponId,
        UUID userId,
        UUID orderId,
        BigDecimal discountAmount,
        RedemptionStatus redemptionStatus,
        Instant redeemedAt
        ) {}
