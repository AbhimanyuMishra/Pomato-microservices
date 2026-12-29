package com.pomato.catalog.dto.request;
        import com.pomato.catalog.enums.MenuStatus;
import java.util.UUID;
        public record MenusRequest(
            UUID branchId,
        String menuName,
        String description,
        MenuStatus menuStatus,
        Integer displayOrder
        ) {}
