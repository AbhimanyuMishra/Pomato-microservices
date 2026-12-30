package com.pomato.paymentservice.dto.request;
        import com.pomato.paymentservice.enums.RefundStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record RefundsRequest(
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
