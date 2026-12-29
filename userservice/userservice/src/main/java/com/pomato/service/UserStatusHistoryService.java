package com.pomato.userservice.service;

import com.pomato.userservice.entity.UserStatusHistory;
import com.pomato.userservice.dto.request.UserStatusHistoryRequest;
import com.pomato.userservice.dto.response.UserStatusHistoryResponse;
import com.pomato.userservice.repository.UserStatusHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserStatusHistoryService {
    private final UserStatusHistoryRepository repository;

    public UserStatusHistoryService(UserStatusHistoryRepository repository) {
        this.repository = repository;
    }

    public UserStatusHistoryResponse create(UserStatusHistoryRequest request) {
        UserStatusHistory entity = UserStatusHistory.builder()
                .userId(request.userId())
        .previousStatus(request.previousStatus())
        .newStatus(request.newStatus())
        .reason(request.reason())
        .changedBy(request.changedBy())
        .changedAt(request.changedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserStatusHistoryResponse update(UUID id, UserStatusHistoryRequest request) {
        UserStatusHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserStatusHistory not found: " + id));
        entity.setUserId(request.userId());
entity.setPreviousStatus(request.previousStatus());
entity.setNewStatus(request.newStatus());
entity.setReason(request.reason());
entity.setChangedBy(request.changedBy());
entity.setChangedAt(request.changedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserStatusHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserStatusHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserStatusHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserStatusHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserStatusHistoryResponse toResponse(UserStatusHistory entity) {
        return new UserStatusHistoryResponse(
        entity.getHistoryId(),
        entity.getUserId(),
        entity.getPreviousStatus(),
        entity.getNewStatus(),
        entity.getReason(),
        entity.getChangedBy(),
        entity.getChangedAt()
        );
    }
}
