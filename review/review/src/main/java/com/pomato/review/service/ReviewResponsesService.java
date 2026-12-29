package com.pomato.review.service;

import com.pomato.review.entity.ReviewResponses;
import com.pomato.review.dto.request.ReviewResponsesRequest;
import com.pomato.review.dto.response.ReviewResponsesResponse;
import com.pomato.review.repository.ReviewResponsesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReviewResponsesService {
    private final ReviewResponsesRepository repository;

    public ReviewResponsesService(ReviewResponsesRepository repository) {
        this.repository = repository;
    }

    public ReviewResponsesResponse create(ReviewResponsesRequest request) {
        ReviewResponses entity = ReviewResponses.builder()
                .reviewId(request.reviewId())
        .restaurantId(request.restaurantId())
        .respondedBy(request.respondedBy())
        .responseText(request.responseText())
                .build();
        return toResponse(repository.save(entity));
    }

    public ReviewResponsesResponse update(UUID id, ReviewResponsesRequest request) {
        ReviewResponses entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ReviewResponses not found: " + id));
        entity.setReviewId(request.reviewId());
entity.setRestaurantId(request.restaurantId());
entity.setRespondedBy(request.respondedBy());
entity.setResponseText(request.responseText());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ReviewResponsesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ReviewResponses not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ReviewResponsesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ReviewResponses not found: " + id);
        }
        repository.deleteById(id);
    }

    private ReviewResponsesResponse toResponse(ReviewResponses entity) {
        return new ReviewResponsesResponse(
        entity.getResponseId(),
        entity.getReviewId(),
        entity.getRestaurantId(),
        entity.getRespondedBy(),
        entity.getResponseText(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
