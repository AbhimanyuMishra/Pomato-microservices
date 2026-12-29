package com.pomato.restaurant.dto.request;
        import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import java.time.Instant;
import java.util.UUID;
        public record RestaurantStatusHistoryRequest(
            UUID restaurantId,
        RestaurantOperationalStatus previousStatus,
        RestaurantOperationalStatus newStatus,
        String reason,
        UUID changedBy,
        Instant changedAt
        ) {}
