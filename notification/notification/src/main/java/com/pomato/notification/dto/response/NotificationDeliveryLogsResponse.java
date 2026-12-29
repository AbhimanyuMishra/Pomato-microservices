package com.pomato.notification.dto.response;
        import com.pomato.notification.enums.DeliveryLogStatus;
import java.time.Instant;
import java.util.UUID;
        public record NotificationDeliveryLogsResponse(
            UUID logId,
        UUID notificationId,
        String provider,
        String providerMessageId,
        DeliveryLogStatus deliveryStatus,
        String failureReason,
        Integer retryCount,
        Instant deliveredAt,
        Instant createdAt
        ) {}
