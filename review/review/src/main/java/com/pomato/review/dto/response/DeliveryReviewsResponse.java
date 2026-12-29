package com.pomato.review.dto.response;
        import com.pomato.review.enums.ReviewStatus;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryReviewsResponse(
            UUID reviewId,
        UUID userId,
        UUID agentId,
        UUID orderId,
        Short rating,
        String reviewDescription,
        ReviewStatus reviewStatus,
        Instant createdAt,
        Instant updatedAt
        ) {}
