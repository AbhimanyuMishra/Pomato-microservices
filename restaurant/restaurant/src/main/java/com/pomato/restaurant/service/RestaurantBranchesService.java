package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantBranches;
import com.pomato.restaurant.dto.request.RestaurantBranchesRequest;
import com.pomato.restaurant.dto.response.RestaurantBranchesResponse;
import com.pomato.restaurant.repository.RestaurantBranchesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantBranchesService {
    private final RestaurantBranchesRepository repository;

    public RestaurantBranchesService(RestaurantBranchesRepository repository) {
        this.repository = repository;
    }

    public RestaurantBranchesResponse create(RestaurantBranchesRequest request) {
        RestaurantBranches entity = RestaurantBranches.builder()
                .restaurantId(request.restaurantId())
        .branchName(request.branchName())
        .branchCode(request.branchCode())
        .phone(request.phone())
        .email(request.email())
        .operationalStatus(request.operationalStatus())
        .timezone(request.timezone())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantBranchesResponse update(UUID id, RestaurantBranchesRequest request) {
        RestaurantBranches entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantBranches not found: " + id));
        entity.setRestaurantId(request.restaurantId());
entity.setBranchName(request.branchName());
entity.setBranchCode(request.branchCode());
entity.setPhone(request.phone());
entity.setEmail(request.email());
entity.setOperationalStatus(request.operationalStatus());
entity.setTimezone(request.timezone());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantBranchesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantBranches not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantBranchesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantBranches not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantBranchesResponse toResponse(RestaurantBranches entity) {
        return new RestaurantBranchesResponse(
        entity.getBranchId(),
        entity.getRestaurantId(),
        entity.getBranchName(),
        entity.getBranchCode(),
        entity.getPhone(),
        entity.getEmail(),
        entity.getOperationalStatus(),
        entity.getTimezone(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
