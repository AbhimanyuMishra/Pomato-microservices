package com.pomato.restaurant.entity;

import com.pomato.restaurant.enums.DayOfWeek;
import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.UUID;
import lombok.*;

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
    @Column(name = "day_of_week", length = 15)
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
