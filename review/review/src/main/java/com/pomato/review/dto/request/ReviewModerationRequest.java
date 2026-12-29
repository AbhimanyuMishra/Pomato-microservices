package com.pomato.review.dto.request;
        import com.pomato.review.enums.ModerationStatus;
import java.time.Instant;
import java.util.UUID;
        public record ReviewModerationRequest(
            UUID reviewId,
        UUID moderatorId,
        ModerationStatus moderationStatus,
        String moderationReason,
        Instant moderatedAt
        ) {}
