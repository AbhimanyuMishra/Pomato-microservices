package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryAgents;
import com.pomato.deliveryservice.dto.request.DeliveryAgentsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAgentsResponse;
import com.pomato.deliveryservice.repository.DeliveryAgentsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryAgentsService {
    private final DeliveryAgentsRepository repository;

    public DeliveryAgentsService(DeliveryAgentsRepository repository) {
        this.repository = repository;
    }

    public DeliveryAgentsResponse create(DeliveryAgentsRequest request) {
        DeliveryAgents entity = DeliveryAgents.builder()
                .userId(request.userId())
        .vehicleType(request.vehicleType())
        .vehicleRegistrationNumber(request.vehicleRegistrationNumber())
        .drivingLicenseNumber(request.drivingLicenseNumber())
        .verificationStatus(request.verificationStatus())
        .availabilityStatus(request.availabilityStatus())
        .onboardingStatus(request.onboardingStatus())
        .rating(request.rating())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryAgentsResponse update(UUID id, DeliveryAgentsRequest request) {
        DeliveryAgents entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgents not found: " + id));
        entity.setUserId(request.userId());
entity.setVehicleType(request.vehicleType());
entity.setVehicleRegistrationNumber(request.vehicleRegistrationNumber());
entity.setDrivingLicenseNumber(request.drivingLicenseNumber());
entity.setVerificationStatus(request.verificationStatus());
entity.setAvailabilityStatus(request.availabilityStatus());
entity.setOnboardingStatus(request.onboardingStatus());
entity.setRating(request.rating());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryAgentsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgents not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryAgentsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryAgents not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryAgentsResponse toResponse(DeliveryAgents entity) {
        return new DeliveryAgentsResponse(
        entity.getAgentId(),
        entity.getUserId(),
        entity.getVehicleType(),
        entity.getVehicleRegistrationNumber(),
        entity.getDrivingLicenseNumber(),
        entity.getVerificationStatus(),
        entity.getAvailabilityStatus(),
        entity.getOnboardingStatus(),
        entity.getRating(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
