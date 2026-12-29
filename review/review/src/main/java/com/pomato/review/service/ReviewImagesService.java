package com.pomato.review.service;

import com.pomato.review.entity.ReviewImages;
import com.pomato.review.dto.request.ReviewImagesRequest;
import com.pomato.review.dto.response.ReviewImagesResponse;
import com.pomato.review.repository.ReviewImagesRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReviewImagesService {
    private final ReviewImagesRepository repository;

    public ReviewImagesService(ReviewImagesRepository repository) {
        this.repository = repository;
    }

    public ReviewImagesResponse create(ReviewImagesRequest request) {
        ReviewImages entity = ReviewImages.builder()
                .reviewId(request.reviewId())
        .imageUrl(request.imageUrl())
        .uploadedAt(request.uploadedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public ReviewImagesResponse update(UUID id, ReviewImagesRequest request) {
        ReviewImages entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ReviewImages not found: " + id));
        entity.setReviewId(request.reviewId());
entity.setImageUrl(request.imageUrl());
entity.setUploadedAt(request.uploadedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ReviewImagesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ReviewImages not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ReviewImagesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ReviewImages not found: " + id);
        }
        repository.deleteById(id);
    }

    private ReviewImagesResponse toResponse(ReviewImages entity) {
        return new ReviewImagesResponse(
        entity.getImageId(),
        entity.getReviewId(),
        entity.getImageUrl(),
        entity.getUploadedAt()
        );
    }
}
