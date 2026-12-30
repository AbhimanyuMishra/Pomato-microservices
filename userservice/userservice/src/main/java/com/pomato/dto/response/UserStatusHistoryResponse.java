package com.pomato.dto.response;
        import com.pomato.enums.AccountStatus;
import java.time.Instant;
import java.util.UUID;
        public record UserStatusHistoryResponse(
            UUID historyId,
        UUID userId,
        AccountStatus previousStatus,
        AccountStatus newStatus,
        String reason,
        UUID changedBy,
        Instant changedAt
        ) {}
