package com.pomato.paymentservice.dto.response;
        import com.pomato.paymentservice.enums.PaymentAttemptStatus;
import java.time.Instant;
import java.util.UUID;
        public record PaymentAttemptsResponse(
            UUID attemptId,
        UUID paymentId,
        String providerOrderId,
        String providerPaymentId,
        Integer attemptNumber,
        PaymentAttemptStatus attemptStatus,
        String failureCode,
        String failureMessage,
        Instant attemptedAt
        ) {}
