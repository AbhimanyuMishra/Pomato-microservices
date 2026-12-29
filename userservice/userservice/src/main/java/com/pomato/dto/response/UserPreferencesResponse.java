package com.pomato.userservice.dto.response;
        import com.pomato.user.enums.VegetarianPreference;
import java.time.Instant;
import java.util.UUID;
        public record UserPreferencesResponse(
            UUID preferenceId,
        UUID userId,
        String preferredLanguage,
        String preferredCurrency,
        VegetarianPreference vegetarianPreference,
        Boolean marketingNotifications,
        Boolean orderNotifications,
        Instant createdAt,
        Instant updatedAt
        ) {}
