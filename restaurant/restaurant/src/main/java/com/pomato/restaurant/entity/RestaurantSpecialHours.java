package com.pomato.restaurant.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "restaurant_special_hours")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantSpecialHours {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "special_hours_id")
    private UUID specialHoursId;

    @Column(name = "branch_id")
    private UUID branchId;

    @Column(name = "special_date")
    private LocalDate specialDate;

    @Column(name = "opening_time")
    private LocalTime openingTime;

    @Column(name = "closing_time")
    private LocalTime closingTime;

    @Column(name = "is_closed")
    private Boolean isClosed;

    @Column(name = "reason", length = 255)
    private String reason;

}