package com.pomato.paymentservice.entity;

import com.pomato.paymentservice.enums.PaymentAttemptStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "payment_attempts")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentAttempts {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "attempt_id")
    private UUID attemptId;

    @Column(name = "payment_id")
    private UUID paymentId;

    @Column(name = "provider_order_id", length = 255)
    private String providerOrderId;

    @Column(name = "provider_payment_id", length = 255)
    private String providerPaymentId;

    @Column(name = "attempt_number")
    private Integer attemptNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "attempt_status", length = 30)
    private PaymentAttemptStatus attemptStatus;

    @Column(name = "failure_code", length = 100)
    private String failureCode;

    @Column(name = "failure_message")
    private String failureMessage;

    @Column(name = "attempted_at")
    private Instant attemptedAt;

}
