package com.pomato.restaurant.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "restaurant_opening_hours")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantOpeningHours {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "opening_hours_id")
    private UUID openingHoursId;

    @Column(name = "branch_id")
    private UUID branchId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(name = "opening_time")
    private LocalTime openingTime;

    @Column(name = "closing_time")
    private LocalTime closingTime;

    @Column(name = "closes_next_day")
    private Boolean closesNextDay;

    @Column(name = "is_closed")
    private Boolean isClosed;

}
