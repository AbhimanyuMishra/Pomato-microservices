package com.pomato.userservice.dto.request;
        import com.pomato.user.entity.UserRoleId;
import java.util.UUID;
        public record UserRolesRequest(
            UserRoleId id,
        UUID assignedBy
        ) {}
