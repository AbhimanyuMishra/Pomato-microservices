package com.pomato.entity;

import com.pomato.enums.VegetarianPreference;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "user_preferences")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferences {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "preference_id")
    private UUID preferenceId;

    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "preferred_language", length = 20)
    private String preferredLanguage;

    @Column(name = "preferred_currency", length = 3)
    private String preferredCurrency;

    @Enumerated(EnumType.STRING)
    @Column(name = "vegetarian_preference", length = 30)
    private VegetarianPreference vegetarianPreference;

    @Column(name = "marketing_notifications")
    private Boolean marketingNotifications;

    @Column(name = "order_notifications")
    private Boolean orderNotifications;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}
