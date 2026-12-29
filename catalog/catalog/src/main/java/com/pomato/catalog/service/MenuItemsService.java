package com.pomato.catalog.service;

import com.pomato.catalog.entity.MenuItems;
import com.pomato.catalog.dto.request.MenuItemsRequest;
import com.pomato.catalog.dto.response.MenuItemsResponse;
import com.pomato.catalog.repository.MenuItemsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MenuItemsService {
    private final MenuItemsRepository repository;

    public MenuItemsService(MenuItemsRepository repository) {
        this.repository = repository;
    }

    public MenuItemsResponse create(MenuItemsRequest request) {
        MenuItems entity = MenuItems.builder()
                .categoryId(request.categoryId())
        .itemName(request.itemName())
        .description(request.description())
        .itemImageUrl(request.itemImageUrl())
        .basePrice(request.basePrice())
        .currency(request.currency())
        .foodType(request.foodType())
        .spiceLevel(request.spiceLevel())
        .preparationTimeMinutes(request.preparationTimeMinutes())
        .itemStatus(request.itemStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public MenuItemsResponse update(UUID id, MenuItemsRequest request) {
        MenuItems entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("MenuItems not found: " + id));
        entity.setCategoryId(request.categoryId());
entity.setItemName(request.itemName());
entity.setDescription(request.description());
entity.setItemImageUrl(request.itemImageUrl());
entity.setBasePrice(request.basePrice());
entity.setCurrency(request.currency());
entity.setFoodType(request.foodType());
entity.setSpiceLevel(request.spiceLevel());
entity.setPreparationTimeMinutes(request.preparationTimeMinutes());
entity.setItemStatus(request.itemStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public MenuItemsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("MenuItems not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<MenuItemsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("MenuItems not found: " + id);
        }
        repository.deleteById(id);
    }

    private MenuItemsResponse toResponse(MenuItems entity) {
        return new MenuItemsResponse(
        entity.getItemId(),
        entity.getCategoryId(),
        entity.getItemName(),
        entity.getDescription(),
        entity.getItemImageUrl(),
        entity.getBasePrice(),
        entity.getCurrency(),
        entity.getFoodType(),
        entity.getSpiceLevel(),
        entity.getPreparationTimeMinutes(),
        entity.getItemStatus(),
        entity.getCreatedAt(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
