package com.pomato.catalog.service;

import com.pomato.catalog.entity.Menus;
import com.pomato.catalog.dto.request.MenusRequest;
import com.pomato.catalog.dto.response.MenusResponse;
import com.pomato.catalog.repository.MenusRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MenusService {
    private final MenusRepository repository;

    public MenusService(MenusRepository repository) {
        this.repository = repository;
    }

    public MenusResponse create(MenusRequest request) {
        Menus entity = Menus.builder()
                .branchId(request.branchId())
        .menuName(request.menuName())
        .description(request.description())
        .menuStatus(request.menuStatus())
        .displayOrder(request.displayOrder())
                .build();
        return toResponse(repository.save(entity));
    }

    public MenusResponse update(UUID id, MenusRequest request) {
        Menus entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Menus not found: " + id));
        entity.setBranchId(request.branchId());
entity.setMenuName(request.menuName());
entity.setDescription(request.description());
entity.setMenuStatus(request.menuStatus());
entity.setDisplayOrder(request.displayOrder());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public MenusResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Menus not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<MenusResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Menus not found: " + id);
        }
        repository.deleteById(id);
    }

    private MenusResponse toResponse(Menus entity) {
        return new MenusResponse(
        entity.getMenuId(),
        entity.getBranchId(),
        entity.getMenuName(),
        entity.getDescription(),
        entity.getMenuStatus(),
        entity.getDisplayOrder(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
