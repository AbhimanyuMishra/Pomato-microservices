package com.pomato.paymentservice.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.pomato.paymentservice.enums.WebhookProcessingStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "payment_webhook_events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentWebhookEvents {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "webhook_event_id")
    private UUID webhookEventId;

    @Column(name = "provider_event_id", length = 255)
    private String providerEventId;

    @Column(name = "event_type", length = 100)
    private String eventType;

    @Column(name = "payment_id")
    private UUID paymentId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", columnDefinition = "jsonb")
    private JsonNode payload;

    @Column(name = "signature_verified")
    private Boolean signatureVerified;

    @Enumerated(EnumType.STRING)
    @Column(name = "processing_status", length = 30)
    private WebhookProcessingStatus processingStatus;

    @Column(name = "received_at")
    private Instant receivedAt;

    @Column(name = "processed_at")
    private Instant processedAt;

}
