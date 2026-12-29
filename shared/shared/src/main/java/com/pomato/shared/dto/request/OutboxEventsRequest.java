package com.pomato.shared.dto.request;
        import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.UUID;
        public record OutboxEventsRequest(
            UUID aggregateId,
        String aggregateType,
        String eventType,
        Integer eventVersion,
        JsonNode payload,
        UUID correlationId,
        Instant publishedAt,
        String publishStatus,
        Integer retryCount
        ) {}
