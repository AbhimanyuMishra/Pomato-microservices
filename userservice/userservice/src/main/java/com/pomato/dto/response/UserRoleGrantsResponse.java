package com.pomato.dto.response;
        import com.pomato.enums.GrantStatus;
import com.pomato.enums.UserRole;
import java.time.Instant;
import java.util.UUID;
        public record UserRoleGrantsResponse(
            UUID grantId,
        UUID userId,
        UserRole role,
        GrantStatus grantStatus,
        UUID grantedBy,
        Instant grantedAt,
        Instant revokedAt
        ) {}
