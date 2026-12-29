package com.pomato.paymentservice.service;

import com.pomato.paymentservice.entity.Payments;
import com.pomato.paymentservice.dto.request.PaymentsRequest;
import com.pomato.paymentservice.dto.response.PaymentsResponse;
import com.pomato.paymentservice.repository.PaymentsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentsService {
    private final PaymentsRepository repository;

    public PaymentsService(PaymentsRepository repository) {
        this.repository = repository;
    }

    public PaymentsResponse create(PaymentsRequest request) {
        Payments entity = Payments.builder()
                .orderId(request.orderId())
        .userId(request.userId())
        .amount(request.amount())
        .currency(request.currency())
        .paymentMethod(request.paymentMethod())
        .paymentProvider(request.paymentProvider())
        .paymentStatus(request.paymentStatus())
        .providerPaymentId(request.providerPaymentId())
        .idempotencyKey(request.idempotencyKey())
        .paidAt(request.paidAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public PaymentsResponse update(UUID id, PaymentsRequest request) {
        Payments entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Payments not found: " + id));
        entity.setOrderId(request.orderId());
entity.setUserId(request.userId());
entity.setAmount(request.amount());
entity.setCurrency(request.currency());
entity.setPaymentMethod(request.paymentMethod());
entity.setPaymentProvider(request.paymentProvider());
entity.setPaymentStatus(request.paymentStatus());
entity.setProviderPaymentId(request.providerPaymentId());
entity.setIdempotencyKey(request.idempotencyKey());
entity.setPaidAt(request.paidAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PaymentsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Payments not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PaymentsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Payments not found: " + id);
        }
        repository.deleteById(id);
    }

    private PaymentsResponse toResponse(Payments entity) {
        return new PaymentsResponse(
        entity.getPaymentId(),
        entity.getOrderId(),
        entity.getUserId(),
        entity.getAmount(),
        entity.getCurrency(),
        entity.getPaymentMethod(),
        entity.getPaymentProvider(),
        entity.getPaymentStatus(),
        entity.getProviderPaymentId(),
        entity.getIdempotencyKey(),
        entity.getPaidAt(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
