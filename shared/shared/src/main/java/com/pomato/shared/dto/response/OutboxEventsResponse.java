package com.pomato.shared.dto.response;
        import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;
        public record OutboxEventsResponse(
            UUID eventId,
        UUID aggregateId,
        String aggregateType,
        String eventType,
        Integer eventVersion,
        JsonNode payload,
        UUID correlationId,
        Instant createdAt,
        Instant publishedAt,
        String publishStatus,
        Integer retryCount
        ) {}
