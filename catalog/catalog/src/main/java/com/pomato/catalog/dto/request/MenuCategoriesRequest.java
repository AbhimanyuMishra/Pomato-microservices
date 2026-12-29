package com.pomato.catalog.dto.request;
        import com.pomato.catalog.enums.CategoryStatus;
import java.util.UUID;
        public record MenuCategoriesRequest(
            UUID menuId,
        String categoryName,
        String description,
        String imageUrl,
        Integer displayOrder,
        CategoryStatus categoryStatus
        ) {}
