package com.pomato.shared.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.pomato.shared.enums.DeadLetterStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "dead_letter_events")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeadLetterEvents {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "dead_letter_id")
    private UUID deadLetterId;

    @Column(name = "event_id")
    private UUID eventId;

    @Column(name = "source_service", length = 100)
    private String sourceService;

    @Column(name = "destination_service", length = 100)
    private String destinationService;

    @Column(name = "event_type", length = 150)
    private String eventType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", columnDefinition = "jsonb")
    private JsonNode payload;

    @Column(name = "error_message")
    private String errorMessage;

    @Column(name = "retry_count")
    private Integer retryCount;

    @Column(name = "failed_at")
    private Instant failedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;

    @Column(name = "processing_status", length = 30)
    private String processingStatus;

}