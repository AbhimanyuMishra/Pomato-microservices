package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantStatusHistory;
import com.pomato.restaurant.dto.request.RestaurantStatusHistoryRequest;
import com.pomato.restaurant.dto.response.RestaurantStatusHistoryResponse;
import com.pomato.restaurant.repository.RestaurantStatusHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantStatusHistoryService {
    private final RestaurantStatusHistoryRepository repository;

    public RestaurantStatusHistoryService(RestaurantStatusHistoryRepository repository) {
        this.repository = repository;
    }

    public RestaurantStatusHistoryResponse create(RestaurantStatusHistoryRequest request) {
        RestaurantStatusHistory entity = RestaurantStatusHistory.builder()
                .restaurantId(request.restaurantId())
        .previousStatus(request.previousStatus())
        .newStatus(request.newStatus())
        .reason(request.reason())
        .changedBy(request.changedBy())
        .changedAt(request.changedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantStatusHistoryResponse update(UUID id, RestaurantStatusHistoryRequest request) {
        RestaurantStatusHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantStatusHistory not found: " + id));
        entity.setRestaurantId(request.restaurantId());
entity.setPreviousStatus(request.previousStatus());
entity.setNewStatus(request.newStatus());
entity.setReason(request.reason());
entity.setChangedBy(request.changedBy());
entity.setChangedAt(request.changedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantStatusHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantStatusHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantStatusHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantStatusHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantStatusHistoryResponse toResponse(RestaurantStatusHistory entity) {
        return new RestaurantStatusHistoryResponse(
        entity.getHistoryId(),
        entity.getRestaurantId(),
        entity.getPreviousStatus(),
        entity.getNewStatus(),
        entity.getReason(),
        entity.getChangedBy(),
        entity.getChangedAt()
        );
    }
}
