package com.pomato.identity.dto.response;
        import com.pomato.identity.enums.SessionStatus;
import java.time.Instant;
import java.util.UUID;
        public record UserSessionsResponse(
            UUID sessionId,
        UUID userId,
        String deviceName,
        String deviceType,
        String ipAddress,
        String userAgent,
        SessionStatus sessionStatus,
        Instant lastActiveAt,
        Instant expiresAt,
        Instant createdAt
        ) {}
