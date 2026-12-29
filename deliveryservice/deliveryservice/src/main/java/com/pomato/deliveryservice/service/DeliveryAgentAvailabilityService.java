package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryAgentAvailability;
import com.pomato.deliveryservice.dto.request.DeliveryAgentAvailabilityRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAgentAvailabilityResponse;
import com.pomato.deliveryservice.repository.DeliveryAgentAvailabilityRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryAgentAvailabilityService {
    private final DeliveryAgentAvailabilityRepository repository;

    public DeliveryAgentAvailabilityService(DeliveryAgentAvailabilityRepository repository) {
        this.repository = repository;
    }

    public DeliveryAgentAvailabilityResponse create(DeliveryAgentAvailabilityRequest request) {
        DeliveryAgentAvailability entity = DeliveryAgentAvailability.builder()
                .agentId(request.agentId())
        .availabilityStatus(request.availabilityStatus())
        .latitude(request.latitude())
        .longitude(request.longitude())
        .startedAt(request.startedAt())
        .endedAt(request.endedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryAgentAvailabilityResponse update(UUID id, DeliveryAgentAvailabilityRequest request) {
        DeliveryAgentAvailability entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgentAvailability not found: " + id));
        entity.setAgentId(request.agentId());
entity.setAvailabilityStatus(request.availabilityStatus());
entity.setLatitude(request.latitude());
entity.setLongitude(request.longitude());
entity.setStartedAt(request.startedAt());
entity.setEndedAt(request.endedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryAgentAvailabilityResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgentAvailability not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryAgentAvailabilityResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryAgentAvailability not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryAgentAvailabilityResponse toResponse(DeliveryAgentAvailability entity) {
        return new DeliveryAgentAvailabilityResponse(
        entity.getAvailabilityId(),
        entity.getAgentId(),
        entity.getAvailabilityStatus(),
        entity.getLatitude(),
        entity.getLongitude(),
        entity.getStartedAt(),
        entity.getEndedAt()
        );
    }
}
