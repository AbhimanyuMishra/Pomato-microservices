package com.pomato.shared.dto.response;
        import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;
        public record InboxEventsResponse(
            UUID inboxId,
        UUID eventId,
        String eventType,
        String sourceService,
        JsonNode payload,
        String processingStatus,
        Instant receivedAt,
        Instant processedAt,
        String failureReason
        ) {}
