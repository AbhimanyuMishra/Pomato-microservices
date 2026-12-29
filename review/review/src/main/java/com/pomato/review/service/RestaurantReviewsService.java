package com.pomato.review.service;

import com.pomato.review.entity.RestaurantReviews;
import com.pomato.review.dto.request.RestaurantReviewsRequest;
import com.pomato.review.dto.response.RestaurantReviewsResponse;
import com.pomato.review.repository.RestaurantReviewsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantReviewsService {
    private final RestaurantReviewsRepository repository;

    public RestaurantReviewsService(RestaurantReviewsRepository repository) {
        this.repository = repository;
    }

    public RestaurantReviewsResponse create(RestaurantReviewsRequest request) {
        RestaurantReviews entity = RestaurantReviews.builder()
                .userId(request.userId())
        .restaurantId(request.restaurantId())
        .branchId(request.branchId())
        .orderId(request.orderId())
        .rating(request.rating())
        .reviewTitle(request.reviewTitle())
        .reviewDescription(request.reviewDescription())
        .reviewStatus(request.reviewStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantReviewsResponse update(UUID id, RestaurantReviewsRequest request) {
        RestaurantReviews entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantReviews not found: " + id));
        entity.setUserId(request.userId());
entity.setRestaurantId(request.restaurantId());
entity.setBranchId(request.branchId());
entity.setOrderId(request.orderId());
entity.setRating(request.rating());
entity.setReviewTitle(request.reviewTitle());
entity.setReviewDescription(request.reviewDescription());
entity.setReviewStatus(request.reviewStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantReviewsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantReviews not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantReviewsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantReviews not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantReviewsResponse toResponse(RestaurantReviews entity) {
        return new RestaurantReviewsResponse(
        entity.getReviewId(),
        entity.getUserId(),
        entity.getRestaurantId(),
        entity.getBranchId(),
        entity.getOrderId(),
        entity.getRating(),
        entity.getReviewTitle(),
        entity.getReviewDescription(),
        entity.getReviewStatus(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
