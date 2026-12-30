package com.pomato.restaurant.entity;

import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "restaurant_branches")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantBranches {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "branch_id")
    private UUID branchId;

    @Column(name = "restaurant_id")
    private UUID restaurantId;

    @Column(name = "branch_name", length = 150)
    private String branchName;

    @Column(name = "branch_code", length = 50)
    private String branchCode;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "email", length = 255)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "operational_status", length = 30)
    private RestaurantOperationalStatus operationalStatus;

    @Column(name = "timezone", length = 60)
    private String timezone;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}
