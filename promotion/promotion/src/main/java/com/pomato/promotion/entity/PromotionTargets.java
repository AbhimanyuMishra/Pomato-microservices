package com.pomato.promotion.entity;

import com.pomato.promotion.enums.PromotionTargetType;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "promotion_targets")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionTargets {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "target_id")
    private UUID targetId;

    @Column(name = "campaign_id")
    private UUID campaignId;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_type", length = 30)
    private PromotionTargetType targetType;

    @Column(name = "target_reference_id")
    private UUID targetReferenceId;

    @Column(name = "created_at")
    private Instant createdAt;

}
