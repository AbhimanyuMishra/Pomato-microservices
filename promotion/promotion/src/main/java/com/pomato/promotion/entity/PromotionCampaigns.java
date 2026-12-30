package com.pomato.promotion.entity;

import com.pomato.promotion.enums.CampaignStatus;
import com.pomato.promotion.enums.CampaignType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "promotion_campaigns")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionCampaigns {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "campaign_id")
    private UUID campaignId;

    @Column(name = "campaign_name", length = 200)
    private String campaignName;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "campaign_type", length = 50)
    private CampaignType campaignType;

    @Enumerated(EnumType.STRING)
    @Column(name = "campaign_status", length = 30)
    private CampaignStatus campaignStatus;

    @Column(name = "start_at")
    private Instant startAt;

    @Column(name = "end_at")
    private Instant endAt;

    @Column(name = "budget", precision = 14, scale = 2)
    private BigDecimal budget;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}
