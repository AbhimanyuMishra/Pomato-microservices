package com.pomato.paymentservice.dto.response;
        import com.fasterxml.jackson.databind.JsonNode;
import com.pomato.paymentservice.enums.WebhookProcessingStatus;
import java.time.Instant;
import java.util.UUID;
        public record PaymentWebhookEventsResponse(
            UUID webhookEventId,
        String providerEventId,
        String eventType,
        UUID paymentId,
        JsonNode payload,
        Boolean signatureVerified,
        WebhookProcessingStatus processingStatus,
        Instant receivedAt,
        Instant processedAt
        ) {}
