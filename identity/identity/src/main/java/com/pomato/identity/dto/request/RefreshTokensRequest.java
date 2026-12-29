package com.pomato.identity.dto.request;
        import java.time.Instant;
import java.util.UUID;
        public record RefreshTokensRequest(
            UUID userId,
        UUID tokenFamilyId,
        Instant expiresAt,
        Instant revokedAt,
        UUID replacedByTokenId,
        String deviceInfo,
        String ipAddress
        ) {}
