package com.pomato.orderservice.dto.response;
        import com.pomato.orderservice.enums.CancellationStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record OrderCancellationsResponse(
            UUID cancellationId,
        UUID orderId,
        UUID cancelledBy,
        String cancellationReason,
        String cancellationDescription,
        CancellationStatus cancellationStatus,
        BigDecimal cancellationFee,
        Boolean refundRequired,
        Instant createdAt
        ) {}
