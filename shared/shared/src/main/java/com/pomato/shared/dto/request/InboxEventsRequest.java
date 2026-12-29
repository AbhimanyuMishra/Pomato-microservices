package com.pomato.shared.dto.request;
        import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;
        public record InboxEventsRequest(
            UUID eventId,
        String eventType,
        String sourceService,
        JsonNode payload,
        String processingStatus,
        Instant receivedAt,
        Instant processedAt,
        String failureReason
        ) {}
