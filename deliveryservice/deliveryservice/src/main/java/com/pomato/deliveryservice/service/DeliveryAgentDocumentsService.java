package com.pomato.deliveryservice.service;

import com.pomato.deliveryservice.entity.DeliveryAgentDocuments;
import com.pomato.deliveryservice.dto.request.DeliveryAgentDocumentsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAgentDocumentsResponse;
import com.pomato.deliveryservice.repository.DeliveryAgentDocumentsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeliveryAgentDocumentsService {
    private final DeliveryAgentDocumentsRepository repository;

    public DeliveryAgentDocumentsService(DeliveryAgentDocumentsRepository repository) {
        this.repository = repository;
    }

    public DeliveryAgentDocumentsResponse create(DeliveryAgentDocumentsRequest request) {
        DeliveryAgentDocuments entity = DeliveryAgentDocuments.builder()
                .agentId(request.agentId())
        .documentType(request.documentType())
        .documentNumber(request.documentNumber())
        .documentUrl(request.documentUrl())
        .verificationStatus(request.verificationStatus())
        .verifiedAt(request.verifiedAt())
        .expiryDate(request.expiryDate())
                .build();
        return toResponse(repository.save(entity));
    }

    public DeliveryAgentDocumentsResponse update(UUID id, DeliveryAgentDocumentsRequest request) {
        DeliveryAgentDocuments entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgentDocuments not found: " + id));
        entity.setAgentId(request.agentId());
entity.setDocumentType(request.documentType());
entity.setDocumentNumber(request.documentNumber());
entity.setDocumentUrl(request.documentUrl());
entity.setVerificationStatus(request.verificationStatus());
entity.setVerifiedAt(request.verifiedAt());
entity.setExpiryDate(request.expiryDate());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public DeliveryAgentDocumentsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("DeliveryAgentDocuments not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<DeliveryAgentDocumentsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("DeliveryAgentDocuments not found: " + id);
        }
        repository.deleteById(id);
    }

    private DeliveryAgentDocumentsResponse toResponse(DeliveryAgentDocuments entity) {
        return new DeliveryAgentDocumentsResponse(
        entity.getDocumentId(),
        entity.getAgentId(),
        entity.getDocumentType(),
        entity.getDocumentNumber(),
        entity.getDocumentUrl(),
        entity.getVerificationStatus(),
        entity.getVerifiedAt(),
        entity.getExpiryDate(),
        entity.getCreatedAt()
        );
    }
}
