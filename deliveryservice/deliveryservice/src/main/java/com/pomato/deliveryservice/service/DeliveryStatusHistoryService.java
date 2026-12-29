package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryStatusHistory;
import com.pomato.deliveryservice.dto.request.DeliveryStatusHistoryRequest;
import com.pomato.deliveryservice.dto.response.DeliveryStatusHistoryResponse;
import com.pomato.deliveryservice.repository.DeliveryStatusHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryStatusHistoryService {
    private final DeliveryStatusHistoryRepository repository;

    public DeliveryStatusHistoryService(DeliveryStatusHistoryRepository repository) {
        this.repository = repository;
    }

    public DeliveryStatusHistoryResponse create(DeliveryStatusHistoryRequest request) {
        DeliveryStatusHistory entity = DeliveryStatusHistory.builder()
                .assignmentId(request.assignmentId())
        .previousStatus(request.previousStatus())
        .newStatus(request.newStatus())
        .changedBy(request.changedBy())
        .reason(request.reason())
        .changedAt(request.changedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryStatusHistoryResponse update(UUID id, DeliveryStatusHistoryRequest request) {
        DeliveryStatusHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryStatusHistory not found: " + id));
        entity.setAssignmentId(request.assignmentId());
entity.setPreviousStatus(request.previousStatus());
entity.setNewStatus(request.newStatus());
entity.setChangedBy(request.changedBy());
entity.setReason(request.reason());
entity.setChangedAt(request.changedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryStatusHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryStatusHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryStatusHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryStatusHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryStatusHistoryResponse toResponse(DeliveryStatusHistory entity) {
        return new DeliveryStatusHistoryResponse(
        entity.getHistoryId(),
        entity.getAssignmentId(),
        entity.getPreviousStatus(),
        entity.getNewStatus(),
        entity.getChangedBy(),
        entity.getReason(),
        entity.getChangedAt()
        );
    }
}
