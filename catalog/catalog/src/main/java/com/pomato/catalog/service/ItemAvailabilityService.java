package com.pomato.catalog.service;

import com.pomato.catalog.entity.ItemAvailability;
import com.pomato.catalog.dto.request.ItemAvailabilityRequest;
import com.pomato.catalog.dto.response.ItemAvailabilityResponse;
import com.pomato.catalog.repository.ItemAvailabilityRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemAvailabilityService {
    private final ItemAvailabilityRepository repository;

    public ItemAvailabilityService(ItemAvailabilityRepository repository) {
        this.repository = repository;
    }

    public ItemAvailabilityResponse create(ItemAvailabilityRequest request) {
        ItemAvailability entity = ItemAvailability.builder()
                .itemId(request.itemId())
        .branchId(request.branchId())
        .isAvailable(request.isAvailable())
        .availableQuantity(request.availableQuantity())
        .availabilityStatus(request.availabilityStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public ItemAvailabilityResponse update(UUID id, ItemAvailabilityRequest request) {
        ItemAvailability entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ItemAvailability not found: " + id));
        entity.setItemId(request.itemId());
entity.setBranchId(request.branchId());
entity.setIsAvailable(request.isAvailable());
entity.setAvailableQuantity(request.availableQuantity());
entity.setAvailabilityStatus(request.availabilityStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ItemAvailabilityResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ItemAvailability not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItemAvailabilityResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ItemAvailability not found: " + id);
        }
        repository.deleteById(id);
    }

    private ItemAvailabilityResponse toResponse(ItemAvailability entity) {
        return new ItemAvailabilityResponse(
        entity.getAvailabilityId(),
        entity.getItemId(),
        entity.getBranchId(),
        entity.getIsAvailable(),
        entity.getAvailableQuantity(),
        entity.getAvailabilityStatus(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
