package com.pomato.identity.dto.response;
        import java.time.Instant;
import java.util.UUID;
        public record RefreshTokensResponse(
            UUID tokenId,
        UUID userId,
        UUID tokenFamilyId,
        Instant expiresAt,
        Instant revokedAt,
        UUID replacedByTokenId,
        String deviceInfo,
        String ipAddress,
        Instant createdAt
        ) {}
