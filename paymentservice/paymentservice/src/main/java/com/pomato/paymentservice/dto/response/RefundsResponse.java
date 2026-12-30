package com.pomato.paymentservice.dto.response;
        import com.pomato.paymentservice.enums.RefundStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record RefundsResponse(
            UUID refundId,
        UUID paymentId,
        UUID orderId,
        BigDecimal refundAmount,
        String currency,
        String refundReason,
        RefundStatus refundStatus,
        String providerRefundId,
        Instant initiatedAt,
        Instant completedAt
        ) {}
