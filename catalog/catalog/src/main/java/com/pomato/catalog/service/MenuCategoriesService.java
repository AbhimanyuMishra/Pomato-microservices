package com.pomato.catalog.service;

import com.pomato.catalog.entity.MenuCategories;
import com.pomato.catalog.dto.request.MenuCategoriesRequest;
import com.pomato.catalog.dto.response.MenuCategoriesResponse;
import com.pomato.catalog.repository.MenuCategoriesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MenuCategoriesService {
    private final MenuCategoriesRepository repository;

    public MenuCategoriesService(MenuCategoriesRepository repository) {
        this.repository = repository;
    }

    public MenuCategoriesResponse create(MenuCategoriesRequest request) {
        MenuCategories entity = MenuCategories.builder()
                .menuId(request.menuId())
        .categoryName(request.categoryName())
        .description(request.description())
        .imageUrl(request.imageUrl())
        .displayOrder(request.displayOrder())
        .categoryStatus(request.categoryStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public MenuCategoriesResponse update(UUID id, MenuCategoriesRequest request) {
        MenuCategories entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("MenuCategories not found: " + id));
        entity.setMenuId(request.menuId());
entity.setCategoryName(request.categoryName());
entity.setDescription(request.description());
entity.setImageUrl(request.imageUrl());
entity.setDisplayOrder(request.displayOrder());
entity.setCategoryStatus(request.categoryStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public MenuCategoriesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("MenuCategories not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<MenuCategoriesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("MenuCategories not found: " + id);
        }
        repository.deleteById(id);
    }

    private MenuCategoriesResponse toResponse(MenuCategories entity) {
        return new MenuCategoriesResponse(
        entity.getCategoryId(),
        entity.getMenuId(),
        entity.getCategoryName(),
        entity.getDescription(),
        entity.getImageUrl(),
        entity.getDisplayOrder(),
        entity.getCategoryStatus(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
