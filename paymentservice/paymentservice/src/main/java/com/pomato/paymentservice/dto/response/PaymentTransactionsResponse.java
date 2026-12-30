package com.pomato.paymentservice.dto.response;
        import com.pomato.paymentservice.enums.TransactionStatus;
import com.pomato.paymentservice.enums.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record PaymentTransactionsResponse(
            UUID transactionId,
        UUID paymentId,
        TransactionType transactionType,
        BigDecimal amount,
        String currency,
        TransactionStatus transactionStatus,
        String providerTransactionId,
        Instant createdAt
        ) {}
