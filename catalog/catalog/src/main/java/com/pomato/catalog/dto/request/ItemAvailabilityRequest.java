package com.pomato.catalog.dto.request;
        import com.pomato.catalog.enums.AvailabilityStatus;
import java.util.UUID;
        public record ItemAvailabilityRequest(
            UUID itemId,
        UUID branchId,
        Boolean isAvailable,
        Integer availableQuantity,
        AvailabilityStatus availabilityStatus
        ) {}
