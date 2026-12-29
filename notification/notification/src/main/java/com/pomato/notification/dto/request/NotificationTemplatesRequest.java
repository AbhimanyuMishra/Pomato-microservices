package com.pomato.notification.dto.request;
        import com.pomato.notification.enums.NotificationChannel;
import com.pomato.notification.enums.NotificationType;
        public record NotificationTemplatesRequest(
            String templateName,
        NotificationType notificationType,
        NotificationChannel channel,
        String subjectTemplate,
        String bodyTemplate,
        String languageCode,
        Boolean isActive
        ) {}
