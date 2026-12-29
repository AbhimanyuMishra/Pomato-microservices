package com.pomato.userservice.dto.request;
        import com.pomato.user.enums.GrantStatus;
import com.pomato.userservice.enums.UserRole;
import java.time.Instant;
import java.util.UUID;
        public record UserRoleGrantsRequest(
            UUID userId,
        UserRole role,
        GrantStatus grantStatus,
        UUID grantedBy,
        Instant grantedAt,
        Instant revokedAt
        ) {}
