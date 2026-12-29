package com.pomato.review.service;

import com.pomato.review.entity.ReviewModeration;
import com.pomato.review.dto.request.ReviewModerationRequest;
import com.pomato.review.dto.response.ReviewModerationResponse;
import com.pomato.review.repository.ReviewModerationRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReviewModerationService {
    private final ReviewModerationRepository repository;

    public ReviewModerationService(ReviewModerationRepository repository) {
        this.repository = repository;
    }

    public ReviewModerationResponse create(ReviewModerationRequest request) {
        ReviewModeration entity = ReviewModeration.builder()
                .reviewId(request.reviewId())
        .moderatorId(request.moderatorId())
        .moderationStatus(request.moderationStatus())
        .moderationReason(request.moderationReason())
        .moderatedAt(request.moderatedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public ReviewModerationResponse update(UUID id, ReviewModerationRequest request) {
        ReviewModeration entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ReviewModeration not found: " + id));
        entity.setReviewId(request.reviewId());
entity.setModeratorId(request.moderatorId());
entity.setModerationStatus(request.moderationStatus());
entity.setModerationReason(request.moderationReason());
entity.setModeratedAt(request.moderatedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ReviewModerationResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ReviewModeration not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ReviewModerationResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ReviewModeration not found: " + id);
        }
        repository.deleteById(id);
    }

    private ReviewModerationResponse toResponse(ReviewModeration entity) {
        return new ReviewModerationResponse(
        entity.getModerationId(),
        entity.getReviewId(),
        entity.getModeratorId(),
        entity.getModerationStatus(),
        entity.getModerationReason(),
        entity.getModeratedAt()
        );
    }
}
