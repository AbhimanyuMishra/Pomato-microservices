package com.pomato.entity;

import com.pomato.enums.GrantStatus;
import com.pomato.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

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

    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 30)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(name = "grant_status", length = 30)
    private GrantStatus grantStatus;

    @Column(name = "granted_by")
    private UUID grantedBy;

    @Column(name = "granted_at")
    private Instant grantedAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;

}
