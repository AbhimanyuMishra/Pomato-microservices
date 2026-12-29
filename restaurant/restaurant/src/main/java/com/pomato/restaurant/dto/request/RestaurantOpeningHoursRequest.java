package com.pomato.restaurant.dto.request;
        import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;
        public record RestaurantOpeningHoursRequest(
            UUID branchId,
        DayOfWeek dayOfWeek,
        LocalTime openingTime,
        LocalTime closingTime,
        Boolean closesNextDay,
        Boolean isClosed
        ) {}
