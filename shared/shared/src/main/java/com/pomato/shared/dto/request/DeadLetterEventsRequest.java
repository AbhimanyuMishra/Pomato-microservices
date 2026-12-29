package com.pomato.shared.dto.request;
        import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;
        public record DeadLetterEventsRequest(
            UUID eventId,
        String sourceService,
        String destinationService,
        String eventType,
        JsonNode payload,
        String errorMessage,
        Integer retryCount,
        Instant failedAt,
        Instant resolvedAt,
        String processingStatus
        ) {}
