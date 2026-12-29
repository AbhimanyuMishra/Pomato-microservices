package com.pomato.catalog.dto.response;
        import java.time.Instant;
import java.util.UUID;
        public record ItemImagesResponse(
            UUID imageId,
        UUID itemId,
        String imageUrl,
        Integer displayOrder,
        Boolean isPrimary,
        Instant createdAt
        ) {}
