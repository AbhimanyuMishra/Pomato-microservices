package com.pomato.paymentservice.service;

import com.pomato.paymentservice.entity.Refunds;
import com.pomato.paymentservice.dto.request.RefundsRequest;
import com.pomato.paymentservice.dto.response.RefundsResponse;
import com.pomato.paymentservice.repository.RefundsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RefundsService {
    private final RefundsRepository repository;

    public RefundsService(RefundsRepository repository) {
        this.repository = repository;
    }

    public RefundsResponse create(RefundsRequest request) {
        Refunds entity = Refunds.builder()
                .paymentId(request.paymentId())
        .orderId(request.orderId())
        .refundAmount(request.refundAmount())
        .currency(request.currency())
        .refundReason(request.refundReason())
        .refundStatus(request.refundStatus())
        .providerRefundId(request.providerRefundId())
        .initiatedAt(request.initiatedAt())
        .completedAt(request.completedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public RefundsResponse update(UUID id, RefundsRequest request) {
        Refunds entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Refunds not found: " + id));
        entity.setPaymentId(request.paymentId());
entity.setOrderId(request.orderId());
entity.setRefundAmount(request.refundAmount());
entity.setCurrency(request.currency());
entity.setRefundReason(request.refundReason());
entity.setRefundStatus(request.refundStatus());
entity.setProviderRefundId(request.providerRefundId());
entity.setInitiatedAt(request.initiatedAt());
entity.setCompletedAt(request.completedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RefundsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Refunds not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RefundsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Refunds not found: " + id);
        }
        repository.deleteById(id);
    }

    private RefundsResponse toResponse(Refunds entity) {
        return new RefundsResponse(
        entity.getRefundId(),
        entity.getPaymentId(),
        entity.getOrderId(),
        entity.getRefundAmount(),
        entity.getCurrency(),
        entity.getRefundReason(),
        entity.getRefundStatus(),
        entity.getProviderRefundId(),
        entity.getInitiatedAt(),
        entity.getCompletedAt()
        );
    }
}
