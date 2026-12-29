package com.pomato.review.dto.response;
        import com.pomato.review.enums.ReviewStatus;
import java.time.Instant;
import java.util.UUID;
        public record RestaurantReviewsResponse(
            UUID reviewId,
        UUID userId,
        UUID restaurantId,
        UUID branchId,
        UUID orderId,
        Short rating,
        String reviewTitle,
        String reviewDescription,
        ReviewStatus reviewStatus,
        Instant createdAt,
        Instant updatedAt
        ) {}
