package com.pomato.restaurant.dto.request;
        import java.math.BigDecimal;
import java.util.UUID;
        public record RestaurantAddressesRequest(
            UUID branchId,
        String addressLine1,
        String addressLine2,
        String landmark,
        String locality,
        String city,
        String state,
        String postalCode,
        String countryCode,
        BigDecimal latitude,
        BigDecimal longitude
        ) {}
