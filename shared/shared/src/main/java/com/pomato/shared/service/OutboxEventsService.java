package com.pomato.shared.service;

import com.pomato.shared.entity.OutboxEvents;
import com.pomato.shared.dto.request.OutboxEventsRequest;
import com.pomato.shared.dto.response.OutboxEventsResponse;
import com.pomato.shared.repository.OutboxEventsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OutboxEventsService {
    private final OutboxEventsRepository repository;

    public OutboxEventsService(OutboxEventsRepository repository) {
        this.repository = repository;
    }

    public OutboxEventsResponse create(OutboxEventsRequest request) {
        OutboxEvents entity = OutboxEvents.builder()
                .aggregateId(request.aggregateId())
        .aggregateType(request.aggregateType())
        .eventType(request.eventType())
        .eventVersion(request.eventVersion())
        .payload(request.payload())
        .correlationId(request.correlationId())
        .publishedAt(request.publishedAt())
        .publishStatus(request.publishStatus())
        .retryCount(request.retryCount())
                .build();
        return toResponse(repository.save(entity));
    }

    public OutboxEventsResponse update(UUID id, OutboxEventsRequest request) {
        OutboxEvents entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OutboxEvents not found: " + id));
        entity.setAggregateId(request.aggregateId());
entity.setAggregateType(request.aggregateType());
entity.setEventType(request.eventType());
entity.setEventVersion(request.eventVersion());
entity.setPayload(request.payload());
entity.setCorrelationId(request.correlationId());
entity.setPublishedAt(request.publishedAt());
entity.setPublishStatus(request.publishStatus());
entity.setRetryCount(request.retryCount());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OutboxEventsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OutboxEvents not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OutboxEventsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OutboxEvents not found: " + id);
        }
        repository.deleteById(id);
    }

    private OutboxEventsResponse toResponse(OutboxEvents entity) {
        return new OutboxEventsResponse(
        entity.getEventId(),
        entity.getAggregateId(),
        entity.getAggregateType(),
        entity.getEventType(),
        entity.getEventVersion(),
        entity.getPayload(),
        entity.getCorrelationId(),
        entity.getCreatedAt(),
        entity.getPublishedAt(),
        entity.getPublishStatus(),
        entity.getRetryCount()
        );
    }
}
