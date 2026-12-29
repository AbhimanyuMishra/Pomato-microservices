package com.pomato.notification.dto.request;
        import com.pomato.notification.enums.NotificationChannel;
import com.pomato.notification.enums.NotificationStatus;
import com.pomato.notification.enums.NotificationType;
import java.time.Instant;
import java.util.UUID;
        public record NotificationsRequest(
            UUID userId,
        NotificationType notificationType,
        NotificationChannel channel,
        String title,
        String message,
        UUID referenceId,
        String referenceType,
        NotificationStatus notificationStatus,
        Instant scheduledAt,
        Instant sentAt
        ) {}
