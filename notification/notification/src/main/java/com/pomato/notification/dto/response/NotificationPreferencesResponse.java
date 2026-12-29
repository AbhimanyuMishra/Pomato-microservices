package com.pomato.notification.dto.response;
        import com.pomato.notification.enums.NotificationChannel;
import com.pomato.notification.enums.NotificationType;
import java.time.Instant;
import java.util.UUID;
        public record NotificationPreferencesResponse(
            UUID preferenceId,
        UUID userId,
        NotificationChannel channel,
        NotificationType notificationType,
        Boolean isEnabled,
        Instant updatedAt
        ) {}
