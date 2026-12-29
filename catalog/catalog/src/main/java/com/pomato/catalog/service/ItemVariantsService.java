package com.pomato.catalog.service;

import com.pomato.catalog.entity.ItemVariants;
import com.pomato.catalog.dto.request.ItemVariantsRequest;
import com.pomato.catalog.dto.response.ItemVariantsResponse;
import com.pomato.catalog.repository.ItemVariantsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemVariantsService {
    private final ItemVariantsRepository repository;

    public ItemVariantsService(ItemVariantsRepository repository) {
        this.repository = repository;
    }

    public ItemVariantsResponse create(ItemVariantsRequest request) {
        ItemVariants entity = ItemVariants.builder()
                .itemId(request.itemId())
        .variantName(request.variantName())
        .additionalPrice(request.additionalPrice())
        .isAvailable(request.isAvailable())
                .build();
        return toResponse(repository.save(entity));
    }

    public ItemVariantsResponse update(UUID id, ItemVariantsRequest request) {
        ItemVariants entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ItemVariants not found: " + id));
        entity.setItemId(request.itemId());
entity.setVariantName(request.variantName());
entity.setAdditionalPrice(request.additionalPrice());
entity.setIsAvailable(request.isAvailable());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ItemVariantsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ItemVariants not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItemVariantsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ItemVariants not found: " + id);
        }
        repository.deleteById(id);
    }

    private ItemVariantsResponse toResponse(ItemVariants entity) {
        return new ItemVariantsResponse(
        entity.getVariantId(),
        entity.getItemId(),
        entity.getVariantName(),
        entity.getAdditionalPrice(),
        entity.getIsAvailable(),
        entity.getCreatedAt()
        );
    }
}
