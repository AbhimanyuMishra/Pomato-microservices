package com.pomato.catalog.service;

import com.pomato.catalog.entity.ItemPriceHistory;
import com.pomato.catalog.dto.request.ItemPriceHistoryRequest;
import com.pomato.catalog.dto.response.ItemPriceHistoryResponse;
import com.pomato.catalog.repository.ItemPriceHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ItemPriceHistoryService {
    private final ItemPriceHistoryRepository repository;

    public ItemPriceHistoryService(ItemPriceHistoryRepository repository) {
        this.repository = repository;
    }

    public ItemPriceHistoryResponse create(ItemPriceHistoryRequest request) {
        ItemPriceHistory entity = ItemPriceHistory.builder()
                .itemId(request.itemId())
        .branchId(request.branchId())
        .oldPrice(request.oldPrice())
        .newPrice(request.newPrice())
        .currency(request.currency())
        .changedBy(request.changedBy())
        .effectiveAt(request.effectiveAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public ItemPriceHistoryResponse update(UUID id, ItemPriceHistoryRequest request) {
        ItemPriceHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("ItemPriceHistory not found: " + id));
        entity.setItemId(request.itemId());
entity.setBranchId(request.branchId());
entity.setOldPrice(request.oldPrice());
entity.setNewPrice(request.newPrice());
entity.setCurrency(request.currency());
entity.setChangedBy(request.changedBy());
entity.setEffectiveAt(request.effectiveAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public ItemPriceHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("ItemPriceHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<ItemPriceHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("ItemPriceHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private ItemPriceHistoryResponse toResponse(ItemPriceHistory entity) {
        return new ItemPriceHistoryResponse(
        entity.getPriceHistoryId(),
        entity.getItemId(),
        entity.getBranchId(),
        entity.getOldPrice(),
        entity.getNewPrice(),
        entity.getCurrency(),
        entity.getChangedBy(),
        entity.getEffectiveAt()
        );
    }
}
