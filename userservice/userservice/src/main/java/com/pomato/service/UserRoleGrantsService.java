package com.pomato.userservice.service;

import com.pomato.userservice.entity.UserRoleGrants;
import com.pomato.userservice.dto.request.UserRoleGrantsRequest;
import com.pomato.userservice.dto.response.UserRoleGrantsResponse;
import com.pomato.userservice.repository.UserRoleGrantsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserRoleGrantsService {
    private final UserRoleGrantsRepository repository;

    public UserRoleGrantsService(UserRoleGrantsRepository repository) {
        this.repository = repository;
    }

    public UserRoleGrantsResponse create(UserRoleGrantsRequest request) {
        UserRoleGrants entity = UserRoleGrants.builder()
                .userId(request.userId())
        .role(request.role())
        .grantStatus(request.grantStatus())
        .grantedBy(request.grantedBy())
        .grantedAt(request.grantedAt())
        .revokedAt(request.revokedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserRoleGrantsResponse update(UUID id, UserRoleGrantsRequest request) {
        UserRoleGrants entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserRoleGrants not found: " + id));
        entity.setUserId(request.userId());
entity.setRole(request.role());
entity.setGrantStatus(request.grantStatus());
entity.setGrantedBy(request.grantedBy());
entity.setGrantedAt(request.grantedAt());
entity.setRevokedAt(request.revokedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserRoleGrantsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserRoleGrants not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserRoleGrantsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserRoleGrants not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserRoleGrantsResponse toResponse(UserRoleGrants entity) {
        return new UserRoleGrantsResponse(
        entity.getGrantId(),
        entity.getUserId(),
        entity.getRole(),
        entity.getGrantStatus(),
        entity.getGrantedBy(),
        entity.getGrantedAt(),
        entity.getRevokedAt()
        );
    }
}
