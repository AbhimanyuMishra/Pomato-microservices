package com.pomato.dto.request;
        import com.pomato.enums.VegetarianPreference;
import java.util.UUID;
        public record UserPreferencesRequest(
            UUID userId,
        String preferredLanguage,
        String preferredCurrency,
        VegetarianPreference vegetarianPreference,
        Boolean marketingNotifications,
        Boolean orderNotifications
        ) {}
