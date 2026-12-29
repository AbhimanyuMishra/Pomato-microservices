package com.pomato.notification.dto.response;
        import com.pomato.notification.enums.NotificationChannel;
import com.pomato.notification.enums.NotificationType;
import java.time.Instant;
import java.util.UUID;
        public record NotificationTemplatesResponse(
            UUID templateId,
        String templateName,
        NotificationType notificationType,
        NotificationChannel channel,
        String subjectTemplate,
        String bodyTemplate,
        String languageCode,
        Boolean isActive,
        Instant createdAt,
        Instant updatedAt
        ) {}
