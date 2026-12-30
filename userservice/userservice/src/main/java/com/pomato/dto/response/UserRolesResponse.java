package com.pomato.dto.response;
        import com.pomato.entity.UserRoleId;
import java.time.Instant;
import java.util.UUID;
        public record UserRolesResponse(
            UserRoleId id,
        Instant assignedAt,
        UUID assignedBy
        ) {}
