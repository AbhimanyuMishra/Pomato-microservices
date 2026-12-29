package com.pomato.orderservice.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "order_idempotency")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderIdempotency {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "idempotency_id")
    private UUID idempotencyId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "idempotency_key", length = 255)
    private String idempotencyKey;

    @Column(name = "request_hash", length = 255)
    private String requestHash;

    @Column(name = "order_id")
    private UUID orderId;

    @Column(name = "response_status")
    private Integer responseStatus;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

}
