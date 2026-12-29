package com.pomato.catalog.service;

import com.pomato.catalog.entity.ItemImages;
import com.pomato.catalog.dto.request.ItemImagesRequest;
import com.pomato.catalog.dto.response.ItemImagesResponse;
import com.pomato.catalog.repository.ItemImagesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemImagesService {
    private final ItemImagesRepository repository;

    public ItemImagesService(ItemImagesRepository repository) {
        this.repository = repository;
    }

    public ItemImagesResponse create(ItemImagesRequest request) {
        ItemImages entity = ItemImages.builder()
                .itemId(request.itemId())
        .imageUrl(request.imageUrl())
        .displayOrder(request.displayOrder())
        .isPrimary(request.isPrimary())
                .build();
        return toResponse(repository.save(entity));
    }

    public ItemImagesResponse update(UUID id, ItemImagesRequest request) {
        ItemImages entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ItemImages not found: " + id));
        entity.setItemId(request.itemId());
entity.setImageUrl(request.imageUrl());
entity.setDisplayOrder(request.displayOrder());
entity.setIsPrimary(request.isPrimary());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ItemImagesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ItemImages not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItemImagesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ItemImages not found: " + id);
        }
        repository.deleteById(id);
    }

    private ItemImagesResponse toResponse(ItemImages entity) {
        return new ItemImagesResponse(
        entity.getImageId(),
        entity.getItemId(),
        entity.getImageUrl(),
        entity.getDisplayOrder(),
        entity.getIsPrimary(),
        entity.getCreatedAt()
        );
    }
}
