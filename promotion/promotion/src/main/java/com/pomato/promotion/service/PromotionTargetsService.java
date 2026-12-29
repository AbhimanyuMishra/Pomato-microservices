package com.pomato.promotion.service;

import com.pomato.promotion.entity.PromotionTargets;
import com.pomato.promotion.dto.request.PromotionTargetsRequest;
import com.pomato.promotion.dto.response.PromotionTargetsResponse;
import com.pomato.promotion.repository.PromotionTargetsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PromotionTargetsService {
    private final PromotionTargetsRepository repository;

    public PromotionTargetsService(PromotionTargetsRepository repository) {
        this.repository = repository;
    }

    public PromotionTargetsResponse create(PromotionTargetsRequest request) {
        PromotionTargets entity = PromotionTargets.builder()
                .campaignId(request.campaignId())
        .targetType(request.targetType())
        .targetReferenceId(request.targetReferenceId())
                .build();
        return toResponse(repository.save(entity));
    }

    public PromotionTargetsResponse update(UUID id, PromotionTargetsRequest request) {
        PromotionTargets entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("PromotionTargets not found: " + id));
        entity.setCampaignId(request.campaignId());
entity.setTargetType(request.targetType());
entity.setTargetReferenceId(request.targetReferenceId());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PromotionTargetsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("PromotionTargets not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PromotionTargetsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("PromotionTargets not found: " + id);
        }
        repository.deleteById(id);
    }

    private PromotionTargetsResponse toResponse(PromotionTargets entity) {
        return new PromotionTargetsResponse(
        entity.getTargetId(),
        entity.getCampaignId(),
        entity.getTargetType(),
        entity.getTargetReferenceId(),
        entity.getCreatedAt()
        );
    }
}
