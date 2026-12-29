package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryLocations;
import com.pomato.deliveryservice.dto.request.DeliveryLocationsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryLocationsResponse;
import com.pomato.deliveryservice.repository.DeliveryLocationsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryLocationsService {
    private final DeliveryLocationsRepository repository;

    public DeliveryLocationsService(DeliveryLocationsRepository repository) {
        this.repository = repository;
    }

    public DeliveryLocationsResponse create(DeliveryLocationsRequest request) {
        DeliveryLocations entity = DeliveryLocations.builder()
                .agentId(request.agentId())
        .orderId(request.orderId())
        .latitude(request.latitude())
        .longitude(request.longitude())
        .accuracyMeters(request.accuracyMeters())
        .speed(request.speed())
        .heading(request.heading())
        .recordedAt(request.recordedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryLocationsResponse update(UUID id, DeliveryLocationsRequest request) {
        DeliveryLocations entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryLocations not found: " + id));
        entity.setAgentId(request.agentId());
entity.setOrderId(request.orderId());
entity.setLatitude(request.latitude());
entity.setLongitude(request.longitude());
entity.setAccuracyMeters(request.accuracyMeters());
entity.setSpeed(request.speed());
entity.setHeading(request.heading());
entity.setRecordedAt(request.recordedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryLocationsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryLocations not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryLocationsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryLocations not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryLocationsResponse toResponse(DeliveryLocations entity) {
        return new DeliveryLocationsResponse(
        entity.getLocationId(),
        entity.getAgentId(),
        entity.getOrderId(),
        entity.getLatitude(),
        entity.getLongitude(),
        entity.getAccuracyMeters(),
        entity.getSpeed(),
        entity.getHeading(),
        entity.getRecordedAt()
        );
    }
}
