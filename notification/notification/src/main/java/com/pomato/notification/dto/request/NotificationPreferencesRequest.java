package com.pomato.notification.dto.request;
        import com.pomato.notification.enums.NotificationChannel;
import com.pomato.notification.enums.NotificationType;
import java.util.UUID;
        public record NotificationPreferencesRequest(
            UUID userId,
        NotificationChannel channel,
        NotificationType notificationType,
        Boolean isEnabled
        ) {}
