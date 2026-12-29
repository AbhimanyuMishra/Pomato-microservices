package com.pomato.userservice.service;

import com.pomato.userservice.entity.UserRoles;
import com.pomato.userservice.dto.request.UserRolesRequest;
import com.pomato.userservice.dto.response.UserRolesResponse;
import com.pomato.userservice.repository.UserRolesRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserRolesService {
    private final UserRolesRepository repository;

    public UserRolesService(UserRolesRepository repository) {
        this.repository = repository;
    }

    public UserRolesResponse create(UserRolesRequest request) {
        UserRoles entity = UserRoles.builder()
                .id(request.id())
        .assignedBy(request.assignedBy())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserRolesResponse update(UserRoleId id, UserRolesRequest request) {
        UserRoles entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserRoles not found: " + id));
        entity.setAssignedBy(request.assignedBy());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserRolesResponse getById(UserRoleId id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserRoles not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserRolesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UserRoleId id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserRoles not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserRolesResponse toResponse(UserRoles entity) {
        return new UserRolesResponse(
        entity.getId(),
        entity.getAssignedAt(),
        entity.getAssignedBy()
        );
    }
}
