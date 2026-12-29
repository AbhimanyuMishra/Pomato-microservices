package com.pomato.paymentservice.service;

import com.pomato.paymentservice.entity.PaymentWebhookEvents;
import com.pomato.paymentservice.dto.request.PaymentWebhookEventsRequest;
import com.pomato.paymentservice.dto.response.PaymentWebhookEventsResponse;
import com.pomato.paymentservice.repository.PaymentWebhookEventsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentWebhookEventsService {
    private final PaymentWebhookEventsRepository repository;

    public PaymentWebhookEventsService(PaymentWebhookEventsRepository repository) {
        this.repository = repository;
    }

    public PaymentWebhookEventsResponse create(PaymentWebhookEventsRequest request) {
        PaymentWebhookEvents entity = PaymentWebhookEvents.builder()
                .providerEventId(request.providerEventId())
        .eventType(request.eventType())
        .paymentId(request.paymentId())
        .payload(request.payload())
        .signatureVerified(request.signatureVerified())
        .processingStatus(request.processingStatus())
        .receivedAt(request.receivedAt())
        .processedAt(request.processedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public PaymentWebhookEventsResponse update(UUID id, PaymentWebhookEventsRequest request) {
        PaymentWebhookEvents entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("PaymentWebhookEvents not found: " + id));
        entity.setProviderEventId(request.providerEventId());
entity.setEventType(request.eventType());
entity.setPaymentId(request.paymentId());
entity.setPayload(request.payload());
entity.setSignatureVerified(request.signatureVerified());
entity.setProcessingStatus(request.processingStatus());
entity.setReceivedAt(request.receivedAt());
entity.setProcessedAt(request.processedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PaymentWebhookEventsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("PaymentWebhookEvents not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PaymentWebhookEventsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("PaymentWebhookEvents not found: " + id);
        }
        repository.deleteById(id);
    }

    private PaymentWebhookEventsResponse toResponse(PaymentWebhookEvents entity) {
        return new PaymentWebhookEventsResponse(
        entity.getWebhookEventId(),
        entity.getProviderEventId(),
        entity.getEventType(),
        entity.getPaymentId(),
        entity.getPayload(),
        entity.getSignatureVerified(),
        entity.getProcessingStatus(),
        entity.getReceivedAt(),
        entity.getProcessedAt()
        );
    }
}
