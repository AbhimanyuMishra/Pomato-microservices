package com.pomato.shared.service;

import com.pomato.shared.entity.DeadLetterEvents;
import com.pomato.shared.dto.request.DeadLetterEventsRequest;
import com.pomato.shared.dto.response.DeadLetterEventsResponse;
import com.pomato.shared.repository.DeadLetterEventsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeadLetterEventsService {
    private final DeadLetterEventsRepository repository;

    public DeadLetterEventsService(DeadLetterEventsRepository repository) {
        this.repository = repository;
    }

    public DeadLetterEventsResponse create(DeadLetterEventsRequest request) {
        DeadLetterEvents entity = DeadLetterEvents.builder()
                .eventId(request.eventId())
        .sourceService(request.sourceService())
        .destinationService(request.destinationService())
        .eventType(request.eventType())
        .payload(request.payload())
        .errorMessage(request.errorMessage())
        .retryCount(request.retryCount())
        .failedAt(request.failedAt())
        .resolvedAt(request.resolvedAt())
        .processingStatus(request.processingStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeadLetterEventsResponse update(UUID id, DeadLetterEventsRequest request) {
        DeadLetterEvents entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeadLetterEvents not found: " + id));
        entity.setEventId(request.eventId());
entity.setSourceService(request.sourceService());
entity.setDestinationService(request.destinationService());
entity.setEventType(request.eventType());
entity.setPayload(request.payload());
entity.setErrorMessage(request.errorMessage());
entity.setRetryCount(request.retryCount());
entity.setFailedAt(request.failedAt());
entity.setResolvedAt(request.resolvedAt());
entity.setProcessingStatus(request.processingStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeadLetterEventsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeadLetterEvents not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeadLetterEventsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeadLetterEvents not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeadLetterEventsResponse toResponse(DeadLetterEvents entity) {
        return new DeadLetterEventsResponse(
        entity.getDeadLetterId(),
        entity.getEventId(),
        entity.getSourceService(),
        entity.getDestinationService(),
        entity.getEventType(),
        entity.getPayload(),
        entity.getErrorMessage(),
        entity.getRetryCount(),
        entity.getFailedAt(),
        entity.getResolvedAt(),
        entity.getProcessingStatus()
        );
    }
}
