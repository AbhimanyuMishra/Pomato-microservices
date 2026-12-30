package com.pomato.restaurant.entity;

import com.pomato.restaurant.enums.RestaurantApprovalStatus;
import com.pomato.restaurant.enums.RestaurantOperationalStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "restaurants")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Restaurants {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "restaurant_id")
    private UUID restaurantId;

    @Column(name = "restaurant_name", length = 200)
    private String restaurantName;

    @Column(name = "legal_business_name", length = 255)
    private String legalBusinessName;

    @Column(name = "description")
    private String description;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(name = "cover_image_url")
    private String coverImageUrl;

    @Column(name = "business_email", length = 255)
    private String businessEmail;

    @Column(name = "business_phone", length = 20)
    private String businessPhone;

    @Column(name = "cuisine_description")
    private String cuisineDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_status", length = 30)
    private RestaurantApprovalStatus approvalStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "operational_status", length = 30)
    private RestaurantOperationalStatus operationalStatus;

    @Column(name = "average_rating", precision = 3, scale = 2)
    private BigDecimal averageRating;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Version
    @Column(name = "version")
    private Long version;

}
