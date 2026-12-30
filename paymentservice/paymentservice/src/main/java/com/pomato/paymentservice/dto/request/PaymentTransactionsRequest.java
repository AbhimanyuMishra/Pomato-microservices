package com.pomato.paymentservice.dto.request;
        import com.pomato.paymentservice.enums.TransactionStatus;
import com.pomato.paymentservice.enums.TransactionType;
import java.math.BigDecimal;
import java.util.UUID;
        public record PaymentTransactionsRequest(
            UUID paymentId,
        TransactionType transactionType,
        BigDecimal amount,
        String currency,
        TransactionStatus transactionStatus,
        String providerTransactionId
        ) {}
