package com.pomato.userservice.dto.response;
        import com.pomato.user.enums.AccountStatus;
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
