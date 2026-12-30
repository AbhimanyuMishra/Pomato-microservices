package com.pomato.review.entity;

import com.pomato.review.enums.ReviewStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "restaurant_reviews")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantReviews {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "review_id")
    private UUID reviewId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "restaurant_id")
    private UUID restaurantId;

    @Column(name = "branch_id")
    private UUID branchId;

    @Column(name = "order_id")
    private UUID orderId;

    @Column(name = "rating")
    private Short rating;

    @Column(name = "review_title", length = 150)
    private String reviewTitle;

    @Column(name = "review_description")
    private String reviewDescription;

    @Enumerated(EnumType.STRING)
    @Column(name = "review_status", length = 30)
    private ReviewStatus reviewStatus;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}
