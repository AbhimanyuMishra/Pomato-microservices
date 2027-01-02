package com.pomato.message.event;

import java.time.Instant;
import java.util.UUID;

/**
 * Integration event emitted by User Service after a user is created.
 * This event intentionally contains a minimal user reference, not PII.
 */
public record UserCreatedEvent(
        UUID eventId,
        String eventType,
        Integer eventVersion,
        UUID userId,
        String status,
        Instant createdAt
) {}
