package com.pomato.promotion.service;

import com.pomato.promotion.entity.PromotionCampaigns;
import com.pomato.promotion.dto.request.PromotionCampaignsRequest;
import com.pomato.promotion.dto.response.PromotionCampaignsResponse;
import com.pomato.promotion.repository.PromotionCampaignsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PromotionCampaignsService {
    private final PromotionCampaignsRepository repository;

    public PromotionCampaignsService(PromotionCampaignsRepository repository) {
        this.repository = repository;
    }

    public PromotionCampaignsResponse create(PromotionCampaignsRequest request) {
        PromotionCampaigns entity = PromotionCampaigns.builder()
                .campaignName(request.campaignName())
        .description(request.description())
        .campaignType(request.campaignType())
        .campaignStatus(request.campaignStatus())
        .startAt(request.startAt())
        .endAt(request.endAt())
        .budget(request.budget())
                .build();
        return toResponse(repository.save(entity));
    }

    public PromotionCampaignsResponse update(UUID id, PromotionCampaignsRequest request) {
        PromotionCampaigns entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("PromotionCampaigns not found: " + id));
        entity.setCampaignName(request.campaignName());
entity.setDescription(request.description());
entity.setCampaignType(request.campaignType());
entity.setCampaignStatus(request.campaignStatus());
entity.setStartAt(request.startAt());
entity.setEndAt(request.endAt());
entity.setBudget(request.budget());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public PromotionCampaignsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("PromotionCampaigns not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<PromotionCampaignsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("PromotionCampaigns not found: " + id);
        }
        repository.deleteById(id);
    }

    private PromotionCampaignsResponse toResponse(PromotionCampaigns entity) {
        return new PromotionCampaignsResponse(
        entity.getCampaignId(),
        entity.getCampaignName(),
        entity.getDescription(),
        entity.getCampaignType(),
        entity.getCampaignStatus(),
        entity.getStartAt(),
        entity.getEndAt(),
        entity.getBudget(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
