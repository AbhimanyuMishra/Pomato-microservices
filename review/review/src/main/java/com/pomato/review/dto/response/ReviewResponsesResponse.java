package com.pomato.review.dto.response;
        import java.time.Instant;
import java.util.UUID;
        public record ReviewResponsesResponse(
            UUID responseId,
        UUID reviewId,
        UUID restaurantId,
        UUID respondedBy,
        String responseText,
        Instant createdAt,
        Instant updatedAt
        ) {}
