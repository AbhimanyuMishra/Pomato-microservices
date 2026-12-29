package com.pomato.notification.dto.request;
        import com.pomato.notification.enums.DeliveryLogStatus;
import java.time.Instant;
import java.util.UUID;
        public record NotificationDeliveryLogsRequest(
            UUID notificationId,
        String provider,
        String providerMessageId,
        DeliveryLogStatus deliveryStatus,
        String failureReason,
        Integer retryCount,
        Instant deliveredAt
        ) {}
