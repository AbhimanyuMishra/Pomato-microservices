package com.pomato.orderservice.entity;

import com.pomato.orderservice.enums.OrderChargeType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "order_price_breakdown")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPriceBreakdown {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "breakdown_id")
    private UUID breakdownId;

    @Column(name = "order_id")
    private UUID orderId;

    @Enumerated(EnumType.STRING)
    @Column(name = "charge_type", length = 40)
    private OrderChargeType chargeType;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "amount", precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "currency", length = 3)
    private String currency;

}
