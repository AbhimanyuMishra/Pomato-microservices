package com.pomato.userservice.dto.request;
        import com.pomato.user.enums.AccountStatus;
import java.time.Instant;
import java.util.UUID;
        public record UserStatusHistoryRequest(
            UUID userId,
        AccountStatus previousStatus,
        AccountStatus newStatus,
        String reason,
        UUID changedBy,
        Instant changedAt
        ) {}
