package com.pomato.review.dto.request;
        import com.pomato.review.enums.ReviewStatus;
import java.util.UUID;
        public record DeliveryReviewsRequest(
            UUID userId,
        UUID agentId,
        UUID orderId,
        Short rating,
        String reviewDescription,
        ReviewStatus reviewStatus
        ) {}
