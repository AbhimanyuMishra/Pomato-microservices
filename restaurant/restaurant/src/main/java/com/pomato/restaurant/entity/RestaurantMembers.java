package com.pomato.restaurant.entity;

import com.pomato.restaurant.enums.MembershipStatus;
import com.pomato.restaurant.enums.RestaurantMembershipRole;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "restaurant_members")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantMembers {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "membership_id")
    private UUID membershipId;

    @Column(name = "restaurant_id")
    private UUID restaurantId;

    @Column(name = "user_id")
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_role", length = 30)
    private RestaurantMembershipRole membershipRole;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_status", length = 30)
    private MembershipStatus membershipStatus;

    @Column(name = "invited_by")
    private UUID invitedBy;

    @Column(name = "joined_at")
    private Instant joinedAt;

    @Column(name = "created_at")
    private Instant createdAt;

}
