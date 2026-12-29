package com.pomato.shared.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.pomato.shared.enums.EventProcessingStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "inbox_events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InboxEvents {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "inbox_id")
    private UUID inboxId;

    @Column(name = "event_id")
    private UUID eventId;

    @Column(name = "event_type", length = 150)
    private String eventType;

    @Column(name = "source_service", length = 100)
    private String sourceService;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", columnDefinition = "jsonb")
    private JsonNode payload;

    @Column(name = "processing_status", length = 30)
    private String processingStatus;

    @Column(name = "received_at")
    private Instant receivedAt;

    @Column(name = "processed_at")
    private Instant processedAt;

    @Column(name = "failure_reason")
    private String failureReason;

}