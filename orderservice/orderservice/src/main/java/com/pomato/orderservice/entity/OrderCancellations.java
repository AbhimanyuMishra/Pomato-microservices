package com.pomato.orderservice.entity;

import com.pomato.orderservice.enums.CancellationStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "order_cancellations")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCancellations {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cancellation_id")
    private UUID cancellationId;

    @Column(name = "order_id")
    private UUID orderId;

    @Column(name = "cancelled_by")
    private UUID cancelledBy;

    @Column(name = "cancellation_reason", length = 100)
    private String cancellationReason;

    @Column(name = "cancellation_description")
    private String cancellationDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "cancellation_status", length = 30)
    private CancellationStatus cancellationStatus;

    @Column(name = "cancellation_fee", precision = 12, scale = 2)
    private BigDecimal cancellationFee;

    @Column(name = "refund_required")
    private Boolean refundRequired;

    @Column(name = "created_at")
    private Instant createdAt;

}
