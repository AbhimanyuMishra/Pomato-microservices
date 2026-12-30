package com.pomato.identity.entity;

import com.pomato.identity.enums.LoginMethod;
import com.pomato.identity.enums.LoginStatus;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "login_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "login_id")
    private UUID loginId;

    @Column(name = "user_id")
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "login_method", length = 30)
    private LoginMethod loginMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "login_status", length = 30)
    private LoginStatus loginStatus;

    @Column(name = "failure_reason", length = 255)
    private String failureReason;

    @Column(name = "ip_address", columnDefinition = "inet")
    private String ipAddress;

    @Column(name = "user_agent")
    private String userAgent;

    @Column(name = "logged_in_at")
    private Instant loggedInAt;

}
