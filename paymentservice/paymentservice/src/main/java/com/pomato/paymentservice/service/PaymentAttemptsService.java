package com.pomato.paymentservice.service;

import com.pomato.paymentservice.entity.PaymentAttempts;
import com.pomato.paymentservice.dto.request.PaymentAttemptsRequest;
import com.pomato.paymentservice.dto.response.PaymentAttemptsResponse;
import com.pomato.paymentservice.repository.PaymentAttemptsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentAttemptsService {
    private final PaymentAttemptsRepository repository;

    public PaymentAttemptsService(PaymentAttemptsRepository repository) {
        this.repository = repository;
    }

    public PaymentAttemptsResponse create(PaymentAttemptsRequest request) {
        PaymentAttempts entity = PaymentAttempts.builder()
                .paymentId(request.paymentId())
        .providerOrderId(request.providerOrderId())
        .providerPaymentId(request.providerPaymentId())
        .attemptNumber(request.attemptNumber())
        .attemptStatus(request.attemptStatus())
        .failureCode(request.failureCode())
        .failureMessage(request.failureMessage())
        .attemptedAt(request.attemptedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public PaymentAttemptsResponse update(UUID id, PaymentAttemptsRequest request) {
        PaymentAttempts entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("PaymentAttempts not found: " + id));
        entity.setPaymentId(request.paymentId());
entity.setProviderOrderId(request.providerOrderId());
entity.setProviderPaymentId(request.providerPaymentId());
entity.setAttemptNumber(request.attemptNumber());
entity.setAttemptStatus(request.attemptStatus());
entity.setFailureCode(request.failureCode());
entity.setFailureMessage(request.failureMessage());
entity.setAttemptedAt(request.attemptedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PaymentAttemptsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("PaymentAttempts not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PaymentAttemptsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("PaymentAttempts not found: " + id);
        }
        repository.deleteById(id);
    }

    private PaymentAttemptsResponse toResponse(PaymentAttempts entity) {
        return new PaymentAttemptsResponse(
        entity.getAttemptId(),
        entity.getPaymentId(),
        entity.getProviderOrderId(),
        entity.getProviderPaymentId(),
        entity.getAttemptNumber(),
        entity.getAttemptStatus(),
        entity.getFailureCode(),
        entity.getFailureMessage(),
        entity.getAttemptedAt()
        );
    }
}
