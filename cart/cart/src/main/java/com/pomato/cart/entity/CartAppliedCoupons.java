package com.pomato.cart.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "cart_applied_coupons")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartAppliedCoupons {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cart_coupon_id")
    private UUID cartCouponId;

    @Column(name = "cart_id")
    private UUID cartId;

    @Column(name = "coupon_id")
    private UUID couponId;

    @Column(name = "discount_amount", precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @Column(name = "applied_at")
    private Instant appliedAt;

}