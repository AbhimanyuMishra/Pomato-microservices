package com.pomato.restaurant.dto.response;
        import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import java.time.Instant;
import java.util.UUID;
        public record RestaurantStatusHistoryResponse(
            UUID historyId,
        UUID restaurantId,
        RestaurantOperationalStatus previousStatus,
        RestaurantOperationalStatus newStatus,
        String reason,
        UUID changedBy,
        Instant changedAt
        ) {}
