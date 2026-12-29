package com.pomato.userservice.entity;

import com.pomato.userservice.enums.GrantStatus;
import com.pomato.userservice.enums.UserRole;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "user_role_grants")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRoleGrants {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "grant_id")
    private UUID grantId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "role", length = 30)
    private UserRole role;

    @Column(name = "grant_status", length = 30)
    private GrantStatus grantStatus;

    @Column(name = "granted_by")
    private UUID grantedBy;

    @Column(name = "granted_at")
    private Instant grantedAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

}
