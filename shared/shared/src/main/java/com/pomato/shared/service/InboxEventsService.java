package com.pomato.shared.service;

import com.pomato.shared.entity.InboxEvents;
import com.pomato.shared.dto.request.InboxEventsRequest;
import com.pomato.shared.dto.response.InboxEventsResponse;
import com.pomato.shared.repository.InboxEventsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InboxEventsService {
    private final InboxEventsRepository repository;

    public InboxEventsService(InboxEventsRepository repository) {
        this.repository = repository;
    }

    public InboxEventsResponse create(InboxEventsRequest request) {
        InboxEvents entity = InboxEvents.builder()
                .eventId(request.eventId())
        .eventType(request.eventType())
        .sourceService(request.sourceService())
        .payload(request.payload())
        .processingStatus(request.processingStatus())
        .receivedAt(request.receivedAt())
        .processedAt(request.processedAt())
        .failureReason(request.failureReason())
                .build();
        return toResponse(repository.save(entity));
    }

    public InboxEventsResponse update(UUID id, InboxEventsRequest request) {
        InboxEvents entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("InboxEvents not found: " + id));
        entity.setEventId(request.eventId());
entity.setEventType(request.eventType());
entity.setSourceService(request.sourceService());
entity.setPayload(request.payload());
entity.setProcessingStatus(request.processingStatus());
entity.setReceivedAt(request.receivedAt());
entity.setProcessedAt(request.processedAt());
entity.setFailureReason(request.failureReason());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public InboxEventsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("InboxEvents not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<InboxEventsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("InboxEvents not found: " + id);
        }
        repository.deleteById(id);
    }

    private InboxEventsResponse toResponse(InboxEvents entity) {
        return new InboxEventsResponse(
        entity.getInboxId(),
        entity.getEventId(),
        entity.getEventType(),
        entity.getSourceService(),
        entity.getPayload(),
        entity.getProcessingStatus(),
        entity.getReceivedAt(),
        entity.getProcessedAt(),
        entity.getFailureReason()
        );
    }
}
