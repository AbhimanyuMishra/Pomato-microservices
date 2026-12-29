package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantDocuments;
import com.pomato.restaurant.dto.request.RestaurantDocumentsRequest;
import com.pomato.restaurant.dto.response.RestaurantDocumentsResponse;
import com.pomato.restaurant.repository.RestaurantDocumentsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantDocumentsService {
    private final RestaurantDocumentsRepository repository;

    public RestaurantDocumentsService(RestaurantDocumentsRepository repository) {
        this.repository = repository;
    }

    public RestaurantDocumentsResponse create(RestaurantDocumentsRequest request) {
        RestaurantDocuments entity = RestaurantDocuments.builder()
                .restaurantId(request.restaurantId())
        .branchId(request.branchId())
        .documentType(request.documentType())
        .documentNumber(request.documentNumber())
        .documentUrl(request.documentUrl())
        .verificationStatus(request.verificationStatus())
        .verifiedBy(request.verifiedBy())
        .verifiedAt(request.verifiedAt())
        .expiryDate(request.expiryDate())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantDocumentsResponse update(UUID id, RestaurantDocumentsRequest request) {
        RestaurantDocuments entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantDocuments not found: " + id));
        entity.setRestaurantId(request.restaurantId());
entity.setBranchId(request.branchId());
entity.setDocumentType(request.documentType());
entity.setDocumentNumber(request.documentNumber());
entity.setDocumentUrl(request.documentUrl());
entity.setVerificationStatus(request.verificationStatus());
entity.setVerifiedBy(request.verifiedBy());
entity.setVerifiedAt(request.verifiedAt());
entity.setExpiryDate(request.expiryDate());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantDocumentsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantDocuments not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantDocumentsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantDocuments not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantDocumentsResponse toResponse(RestaurantDocuments entity) {
        return new RestaurantDocumentsResponse(
        entity.getDocumentId(),
        entity.getRestaurantId(),
        entity.getBranchId(),
        entity.getDocumentType(),
        entity.getDocumentNumber(),
        entity.getDocumentUrl(),
        entity.getVerificationStatus(),
        entity.getVerifiedBy(),
        entity.getVerifiedAt(),
        entity.getExpiryDate(),
        entity.getCreatedAt()
        );
    }
}
