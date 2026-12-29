package com.pomato.promotion.dto.response;
        import com.pomato.promotion.enums.PromotionTargetType;
import java.time.Instant;
import java.util.UUID;
        public record PromotionTargetsResponse(
            UUID targetId,
        UUID campaignId,
        PromotionTargetType targetType,
        UUID targetReferenceId,
        Instant createdAt
        ) {}
