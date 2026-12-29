package com.pomato.promotion.dto.request;
        import com.pomato.promotion.enums.PromotionTargetType;
import java.util.UUID;
        public record PromotionTargetsRequest(
            UUID campaignId,
        PromotionTargetType targetType,
        UUID targetReferenceId
        ) {}
