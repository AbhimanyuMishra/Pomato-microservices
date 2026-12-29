package com.pomato.catalog.dto.response;
        import com.pomato.catalog.enums.AvailabilityStatus;
import java.time.Instant;
import java.util.UUID;
        public record ItemAvailabilityResponse(
            UUID availabilityId,
        UUID itemId,
        UUID branchId,
        Boolean isAvailable,
        Integer availableQuantity,
        AvailabilityStatus availabilityStatus,
        Instant updatedAt,
        Long version
        ) {}
