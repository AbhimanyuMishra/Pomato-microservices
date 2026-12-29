package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.Restaurants;
import com.pomato.restaurant.dto.request.RestaurantsRequest;
import com.pomato.restaurant.dto.response.RestaurantsResponse;
import com.pomato.restaurant.repository.RestaurantsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantsService {
    private final RestaurantsRepository repository;

    public RestaurantsService(RestaurantsRepository repository) {
        this.repository = repository;
    }

    public RestaurantsResponse create(RestaurantsRequest request) {
        Restaurants entity = Restaurants.builder()
                .restaurantName(request.restaurantName())
        .legalBusinessName(request.legalBusinessName())
        .description(request.description())
        .logoUrl(request.logoUrl())
        .coverImageUrl(request.coverImageUrl())
        .businessEmail(request.businessEmail())
        .businessPhone(request.businessPhone())
        .cuisineDescription(request.cuisineDescription())
        .approvalStatus(request.approvalStatus())
        .operationalStatus(request.operationalStatus())
        .averageRating(request.averageRating())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantsResponse update(UUID id, RestaurantsRequest request) {
        Restaurants entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Restaurants not found: " + id));
        entity.setRestaurantName(request.restaurantName());
entity.setLegalBusinessName(request.legalBusinessName());
entity.setDescription(request.description());
entity.setLogoUrl(request.logoUrl());
entity.setCoverImageUrl(request.coverImageUrl());
entity.setBusinessEmail(request.businessEmail());
entity.setBusinessPhone(request.businessPhone());
entity.setCuisineDescription(request.cuisineDescription());
entity.setApprovalStatus(request.approvalStatus());
entity.setOperationalStatus(request.operationalStatus());
entity.setAverageRating(request.averageRating());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Restaurants not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Restaurants not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantsResponse toResponse(Restaurants entity) {
        return new RestaurantsResponse(
        entity.getRestaurantId(),
        entity.getRestaurantName(),
        entity.getLegalBusinessName(),
        entity.getDescription(),
        entity.getLogoUrl(),
        entity.getCoverImageUrl(),
        entity.getBusinessEmail(),
        entity.getBusinessPhone(),
        entity.getCuisineDescription(),
        entity.getApprovalStatus(),
        entity.getOperationalStatus(),
        entity.getAverageRating(),
        entity.getCreatedAt(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
