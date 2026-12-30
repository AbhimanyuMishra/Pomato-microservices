package com.pomato.orderservice.entity;

import com.pomato.orderservice.enums.OrderStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "order_status_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "history_id")
    private UUID historyId;

    @Column(name = "order_id")
    private UUID orderId;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_status", length = 40)
    private OrderStatus previousStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", length = 40)
    private OrderStatus newStatus;

    @Column(name = "changed_by")
    private UUID changedBy;

    @Column(name = "change_source", length = 40)
    private String changeSource;

    @Column(name = "reason")
    private String reason;

    @Column(name = "changed_at")
    private Instant changedAt;

}
