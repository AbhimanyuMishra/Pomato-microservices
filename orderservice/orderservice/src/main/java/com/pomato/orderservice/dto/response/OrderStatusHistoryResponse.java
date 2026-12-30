package com.pomato.orderservice.dto.response;
        import com.pomato.orderservice.enums.OrderStatus;
import java.time.Instant;
import java.util.UUID;
        public record OrderStatusHistoryResponse(
            UUID historyId,
        UUID orderId,
        OrderStatus previousStatus,
        OrderStatus newStatus,
        UUID changedBy,
        String changeSource,
        String reason,
        Instant changedAt
        ) {}
