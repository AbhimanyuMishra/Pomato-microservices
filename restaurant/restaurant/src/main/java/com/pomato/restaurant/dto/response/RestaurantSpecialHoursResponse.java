package com.pomato.restaurant.dto.response;
        import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
        public record RestaurantSpecialHoursResponse(
            UUID specialHoursId,
        UUID branchId,
        LocalDate specialDate,
        LocalTime openingTime,
        LocalTime closingTime,
        Boolean isClosed,
        String reason
        ) {}
