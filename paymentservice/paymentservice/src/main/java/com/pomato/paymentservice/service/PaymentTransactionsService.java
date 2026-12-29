package com.pomato.paymentservice.service;

import com.pomato.paymentservice.entity.PaymentTransactions;
import com.pomato.paymentservice.dto.request.PaymentTransactionsRequest;
import com.pomato.paymentservice.dto.response.PaymentTransactionsResponse;
import com.pomato.paymentservice.repository.PaymentTransactionsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentTransactionsService {
    private final PaymentTransactionsRepository repository;

    public PaymentTransactionsService(PaymentTransactionsRepository repository) {
        this.repository = repository;
    }

    public PaymentTransactionsResponse create(PaymentTransactionsRequest request) {
        PaymentTransactions entity = PaymentTransactions.builder()
                .paymentId(request.paymentId())
        .transactionType(request.transactionType())
        .amount(request.amount())
        .currency(request.currency())
        .transactionStatus(request.transactionStatus())
        .providerTransactionId(request.providerTransactionId())
                .build();
        return toResponse(repository.save(entity));
    }

    public PaymentTransactionsResponse update(UUID id, PaymentTransactionsRequest request) {
        PaymentTransactions entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("PaymentTransactions not found: " + id));
        entity.setPaymentId(request.paymentId());
entity.setTransactionType(request.transactionType());
entity.setAmount(request.amount());
entity.setCurrency(request.currency());
entity.setTransactionStatus(request.transactionStatus());
entity.setProviderTransactionId(request.providerTransactionId());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PaymentTransactionsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("PaymentTransactions not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PaymentTransactionsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("PaymentTransactions not found: " + id);
        }
        repository.deleteById(id);
    }

    private PaymentTransactionsResponse toResponse(PaymentTransactions entity) {
        return new PaymentTransactionsResponse(
        entity.getTransactionId(),
        entity.getPaymentId(),
        entity.getTransactionType(),
        entity.getAmount(),
        entity.getCurrency(),
        entity.getTransactionStatus(),
        entity.getProviderTransactionId(),
        entity.getCreatedAt()
        );
    }
}
