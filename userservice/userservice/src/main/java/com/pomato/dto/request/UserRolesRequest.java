package com.pomato.dto.request;
        import com.pomato.entity.UserRoleId;
import java.util.UUID;
        public record UserRolesRequest(
                UserRoleId id,
                UUID assignedBy
        ) {}
