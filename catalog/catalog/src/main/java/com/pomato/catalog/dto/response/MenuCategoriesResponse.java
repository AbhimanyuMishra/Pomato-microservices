package com.pomato.catalog.dto.response;
        import com.pomato.catalog.enums.CategoryStatus;
import java.time.Instant;
import java.util.UUID;
        public record MenuCategoriesResponse(
            UUID categoryId,
        UUID menuId,
        String categoryName,
        String description,
        String imageUrl,
        Integer displayOrder,
        CategoryStatus categoryStatus,
        Instant createdAt,
        Instant updatedAt
        ) {}
