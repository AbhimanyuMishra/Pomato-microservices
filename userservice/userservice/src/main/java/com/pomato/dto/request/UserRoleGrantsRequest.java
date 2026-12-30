package com.pomato.dto.request;
import com.pomato.enums.GrantStatus;
import com.pomato.enums.UserRole;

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
