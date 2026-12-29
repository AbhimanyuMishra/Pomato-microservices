package com.pomato.promotion.dto.request;
        import com.pomato.promotion.enums.CampaignStatus;
import com.pomato.promotion.enums.CampaignType;
import java.math.BigDecimal;
import java.time.Instant;
        public record PromotionCampaignsRequest(
            String campaignName,
        String description,
        CampaignType campaignType,
        CampaignStatus campaignStatus,
        Instant startAt,
        Instant endAt,
        BigDecimal budget
        ) {}
