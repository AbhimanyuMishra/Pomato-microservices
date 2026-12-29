package com.pomato.review.dto.response;
        import java.time.Instant;
import java.util.UUID;
        public record ReviewImagesResponse(
            UUID imageId,
        UUID reviewId,
        String imageUrl,
        Instant uploadedAt
        ) {}
