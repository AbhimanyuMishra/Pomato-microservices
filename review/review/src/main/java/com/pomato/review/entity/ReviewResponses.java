package com.pomato.review.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "review_responses")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponses {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "response_id")
    private UUID responseId;

    @Column(name = "review_id")
    private UUID reviewId;

    @Column(name = "restaurant_id")
    private UUID restaurantId;

    @Column(name = "responded_by")
    private UUID respondedBy;

    @Column(name = "response_text")
    private String responseText;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}