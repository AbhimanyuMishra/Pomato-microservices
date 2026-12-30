package com.pomato.orderservice.dto.request;
        import com.pomato.orderservice.enums.CancellationStatus;
import java.math.BigDecimal;
import java.util.UUID;
        public record OrderCancellationsRequest(
            UUID orderId,
        UUID cancelledBy,
        String cancellationReason,
        String cancellationDescription,
        CancellationStatus cancellationStatus,
        BigDecimal cancellationFee,
        Boolean refundRequired
        ) {}
