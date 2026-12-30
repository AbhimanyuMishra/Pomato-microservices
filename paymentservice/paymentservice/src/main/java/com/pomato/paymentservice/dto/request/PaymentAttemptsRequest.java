package com.pomato.paymentservice.dto.request;
        import com.pomato.paymentservice.enums.PaymentAttemptStatus;
import java.time.Instant;
import java.util.UUID;
        public record PaymentAttemptsRequest(
            UUID paymentId,
        String providerOrderId,
        String providerPaymentId,
        Integer attemptNumber,
        PaymentAttemptStatus attemptStatus,
        String failureCode,
        String failureMessage,
        Instant attemptedAt
        ) {}
