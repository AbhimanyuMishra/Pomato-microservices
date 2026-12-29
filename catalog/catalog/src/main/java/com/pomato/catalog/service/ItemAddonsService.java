package com.pomato.catalog.service;

import com.pomato.catalog.entity.ItemAddons;
import com.pomato.catalog.dto.request.ItemAddonsRequest;
import com.pomato.catalog.dto.response.ItemAddonsResponse;
import com.pomato.catalog.repository.ItemAddonsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemAddonsService {
    private final ItemAddonsRepository repository;

    public ItemAddonsService(ItemAddonsRepository repository) {
        this.repository = repository;
    }

    public ItemAddonsResponse create(ItemAddonsRequest request) {
        ItemAddons entity = ItemAddons.builder()
                .itemId(request.itemId())
        .addonName(request.addonName())
        .description(request.description())
        .additionalPrice(request.additionalPrice())
        .isAvailable(request.isAvailable())
                .build();
        return toResponse(repository.save(entity));
    }

    public ItemAddonsResponse update(UUID id, ItemAddonsRequest request) {
        ItemAddons entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ItemAddons not found: " + id));
        entity.setItemId(request.itemId());
entity.setAddonName(request.addonName());
entity.setDescription(request.description());
entity.setAdditionalPrice(request.additionalPrice());
entity.setIsAvailable(request.isAvailable());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ItemAddonsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ItemAddons not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItemAddonsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ItemAddons not found: " + id);
        }
        repository.deleteById(id);
    }

    private ItemAddonsResponse toResponse(ItemAddons entity) {
        return new ItemAddonsResponse(
        entity.getAddonId(),
        entity.getItemId(),
        entity.getAddonName(),
        entity.getDescription(),
        entity.getAdditionalPrice(),
        entity.getIsAvailable(),
        entity.getCreatedAt()
        );
    }
}
