package com.pomato.orderservice.dto.request;
        import com.pomato.orderservice.enums.OrderStatus;
import java.time.Instant;
import java.util.UUID;
        public record OrderStatusHistoryRequest(
            UUID orderId,
        OrderStatus previousStatus,
        OrderStatus newStatus,
        UUID changedBy,
        String changeSource,
        String reason,
        Instant changedAt
        ) {}
