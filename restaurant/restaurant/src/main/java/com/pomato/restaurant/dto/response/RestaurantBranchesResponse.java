package com.pomato.restaurant.dto.response;
        import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import java.time.Instant;
import java.util.UUID;
        public record RestaurantBranchesResponse(
            UUID branchId,
        UUID restaurantId,
        String branchName,
        String branchCode,
        String phone,
        String email,
        RestaurantOperationalStatus operationalStatus,
        String timezone,
        Instant createdAt,
        Instant updatedAt
        ) {}
