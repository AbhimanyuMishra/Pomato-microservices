package com.pomato.addressservice.service;

import com.pomato.addressservice.entity.AddressUsageHistory;
import com.pomato.addressservice.dto.request.AddressUsageHistoryRequest;
import com.pomato.addressservice.dto.response.AddressUsageHistoryResponse;
import com.pomato.addressservice.repository.AddressUsageHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AddressUsageHistoryService {
    private final AddressUsageHistoryRepository repository;

    public AddressUsageHistoryService(AddressUsageHistoryRepository repository) {
        this.repository = repository;
    }

    public AddressUsageHistoryResponse create(AddressUsageHistoryRequest request) {
        AddressUsageHistory entity = AddressUsageHistory.builder()
                .addressId(request.addressId())
        .userId(request.userId())
        .usageType(request.usageType())
        .usedAt(request.usedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public AddressUsageHistoryResponse update(UUID id, AddressUsageHistoryRequest request) {
        AddressUsageHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("AddressUsageHistory not found: " + id));
        entity.setAddressId(request.addressId());
entity.setUserId(request.userId());
entity.setUsageType(request.usageType());
entity.setUsedAt(request.usedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public AddressUsageHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("AddressUsageHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<AddressUsageHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("AddressUsageHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private AddressUsageHistoryResponse toResponse(AddressUsageHistory entity) {
        return new AddressUsageHistoryResponse(
        entity.getHistoryId(),
        entity.getAddressId(),
        entity.getUserId(),
        entity.getUsageType(),
        entity.getUsedAt()
        );
    }
}
