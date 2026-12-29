package com.pomato.promotion.dto.response;
        import com.pomato.promotion.enums.CampaignStatus;
import com.pomato.promotion.enums.CampaignType;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record PromotionCampaignsResponse(
            UUID campaignId,
        String campaignName,
        String description,
        CampaignType campaignType,
        CampaignStatus campaignStatus,
        Instant startAt,
        Instant endAt,
        BigDecimal budget,
        Instant createdAt,
        Instant updatedAt
        ) {}
