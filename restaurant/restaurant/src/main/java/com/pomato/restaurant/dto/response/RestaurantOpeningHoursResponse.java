package com.pomato.restaurant.dto.response;
        import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;
        public record RestaurantOpeningHoursResponse(
            UUID openingHoursId,
        UUID branchId,
        DayOfWeek dayOfWeek,
        LocalTime openingTime,
        LocalTime closingTime,
        Boolean closesNextDay,
        Boolean isClosed
        ) {}
