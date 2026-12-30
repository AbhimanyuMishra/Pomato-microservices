package com.pomato.review.entity;

import com.pomato.review.enums.ReviewStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "delivery_reviews")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryReviews {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "review_id")
    private UUID reviewId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "agent_id")
    private UUID agentId;

    @Column(name = "order_id")
    private UUID orderId;

    @Column(name = "rating")
    private Short rating;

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
