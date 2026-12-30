package com.pomato.promotion.entity;

import com.pomato.promotion.enums.RedemptionStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "coupon_redemptions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponRedemptions {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "redemption_id")
    private UUID redemptionId;

    @Column(name = "coupon_id")
    private UUID couponId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "order_id")
    private UUID orderId;

    @Column(name = "discount_amount", precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "redemption_status", length = 30)
    private RedemptionStatus redemptionStatus;

    @Column(name = "redeemed_at")
    private Instant redeemedAt;

}
