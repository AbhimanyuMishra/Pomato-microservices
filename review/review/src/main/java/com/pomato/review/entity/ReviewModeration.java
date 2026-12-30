package com.pomato.review.entity;

import com.pomato.review.enums.ModerationStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "review_moderation")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewModeration {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "moderation_id")
    private UUID moderationId;

    @Column(name = "review_id")
    private UUID reviewId;

    @Column(name = "moderator_id")
    private UUID moderatorId;

    @Enumerated(EnumType.STRING)
    @Column(name = "moderation_status", length = 30)
    private ModerationStatus moderationStatus;

    @Column(name = "moderation_reason")
    private String moderationReason;

    @Column(name = "moderated_at")
    private Instant moderatedAt;

}
