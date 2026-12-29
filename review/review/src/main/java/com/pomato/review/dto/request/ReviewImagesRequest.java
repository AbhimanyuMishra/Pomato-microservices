package com.pomato.review.dto.request;
        import java.time.Instant;
import java.util.UUID;
        public record ReviewImagesRequest(
            UUID reviewId,
        String imageUrl,
        Instant uploadedAt
        ) {}
