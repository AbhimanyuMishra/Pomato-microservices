package com.pomato.restaurant.dto.request;
        import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import java.util.UUID;
        public record RestaurantBranchesRequest(
            UUID restaurantId,
        String branchName,
        String branchCode,
        String phone,
        String email,
        RestaurantOperationalStatus operationalStatus,
        String timezone
        ) {}
