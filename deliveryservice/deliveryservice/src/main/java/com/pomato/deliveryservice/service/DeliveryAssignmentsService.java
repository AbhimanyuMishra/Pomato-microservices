package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryAssignments;
import com.pomato.deliveryservice.dto.request.DeliveryAssignmentsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAssignmentsResponse;
import com.pomato.deliveryservice.repository.DeliveryAssignmentsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryAssignmentsService {
    private final DeliveryAssignmentsRepository repository;

    public DeliveryAssignmentsService(DeliveryAssignmentsRepository repository) {
        this.repository = repository;
    }

    public DeliveryAssignmentsResponse create(DeliveryAssignmentsRequest request) {
        DeliveryAssignments entity = DeliveryAssignments.builder()
                .orderId(request.orderId())
        .agentId(request.agentId())
        .assignmentStatus(request.assignmentStatus())
        .assignedAt(request.assignedAt())
        .acceptedAt(request.acceptedAt())
        .rejectedAt(request.rejectedAt())
        .pickedUpAt(request.pickedUpAt())
        .deliveredAt(request.deliveredAt())
        .rejectionReason(request.rejectionReason())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryAssignmentsResponse update(UUID id, DeliveryAssignmentsRequest request) {
        DeliveryAssignments entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAssignments not found: " + id));
        entity.setOrderId(request.orderId());
entity.setAgentId(request.agentId());
entity.setAssignmentStatus(request.assignmentStatus());
entity.setAssignedAt(request.assignedAt());
entity.setAcceptedAt(request.acceptedAt());
entity.setRejectedAt(request.rejectedAt());
entity.setPickedUpAt(request.pickedUpAt());
entity.setDeliveredAt(request.deliveredAt());
entity.setRejectionReason(request.rejectionReason());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryAssignmentsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAssignments not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryAssignmentsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryAssignments not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryAssignmentsResponse toResponse(DeliveryAssignments entity) {
        return new DeliveryAssignmentsResponse(
        entity.getAssignmentId(),
        entity.getOrderId(),
        entity.getAgentId(),
        entity.getAssignmentStatus(),
        entity.getAssignedAt(),
        entity.getAcceptedAt(),
        entity.getRejectedAt(),
        entity.getPickedUpAt(),
        entity.getDeliveredAt(),
        entity.getRejectionReason()
        );
    }
}
