package com.pomato.dto.response;
        import com.pomato.enums.VegetarianPreference;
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
