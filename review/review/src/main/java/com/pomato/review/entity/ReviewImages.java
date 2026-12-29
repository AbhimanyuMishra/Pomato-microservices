package com.pomato.review.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "review_images")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewImages {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "image_id")
    private UUID imageId;

    @Column(name = "review_id")
    private UUID reviewId;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "uploaded_at")
    private Instant uploadedAt;

}