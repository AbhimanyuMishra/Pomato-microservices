package com.pomato.review.dto.response;
        import com.pomato.review.enums.ModerationStatus;
import java.time.Instant;
import java.util.UUID;
        public record ReviewModerationResponse(
            UUID moderationId,
        UUID reviewId,
        UUID moderatorId,
        ModerationStatus moderationStatus,
        String moderationReason,
        Instant moderatedAt
        ) {}
