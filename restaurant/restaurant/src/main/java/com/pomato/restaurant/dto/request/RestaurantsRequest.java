package com.pomato.restaurant.dto.request;
        import com.pomato.restaurant.enums.RestaurantApprovalStatus;
import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import java.math.BigDecimal;
        public record RestaurantsRequest(
            String restaurantName,
        String legalBusinessName,
        String description,
        String logoUrl,
        String coverImageUrl,
        String businessEmail,
        String businessPhone,
        String cuisineDescription,
        RestaurantApprovalStatus approvalStatus,
        RestaurantOperationalStatus operationalStatus,
        BigDecimal averageRating
        ) {}
