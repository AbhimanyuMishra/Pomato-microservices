package com.pomato.catalog.dto.response;
        import com.pomato.catalog.enums.MenuStatus;
import java.time.Instant;
import java.util.UUID;
        public record MenusResponse(
            UUID menuId,
        UUID branchId,
        String menuName,
        String description,
        MenuStatus menuStatus,
        Integer displayOrder,
        Instant createdAt,
        Instant updatedAt
        ) {}
