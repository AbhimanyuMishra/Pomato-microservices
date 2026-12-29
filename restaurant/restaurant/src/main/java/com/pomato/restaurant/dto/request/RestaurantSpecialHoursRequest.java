package com.pomato.restaurant.dto.request;
        import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
        public record RestaurantSpecialHoursRequest(
            UUID branchId,
        LocalDate specialDate,
        LocalTime openingTime,
        LocalTime closingTime,
        Boolean isClosed,
        String reason
        ) {}
