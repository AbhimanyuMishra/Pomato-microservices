package com.pomato.review.dto.request;
        import com.pomato.review.enums.ReviewStatus;
import java.util.UUID;
        public record RestaurantReviewsRequest(
            UUID userId,
        UUID restaurantId,
        UUID branchId,
        UUID orderId,
        Short rating,
        String reviewTitle,
        String reviewDescription,
        ReviewStatus reviewStatus
        ) {}
