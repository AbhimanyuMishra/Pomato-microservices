package com.pomato.userservice.dto.response;
        import com.pomato.user.entity.UserRoleId;
import java.time.Instant;
import java.util.UUID;
        public record UserRolesResponse(
            UserRoleId id,
        Instant assignedAt,
        UUID assignedBy
        ) {}
