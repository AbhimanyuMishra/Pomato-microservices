package com.pomato.catalog.controller;

import com.pomato.catalog.dto.request.MenuCategoriesRequest;
import com.pomato.catalog.dto.response.MenuCategoriesResponse;
import com.pomato.catalog.service.MenuCategoriesService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/menu-categories")
public class MenuCategoriesController {
    private final MenuCategoriesService service;

    public MenuCategoriesController(MenuCategoriesService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MenuCategoriesResponse> create(@RequestBody MenuCategoriesRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<MenuCategoriesResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuCategoriesResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuCategoriesResponse> update(
            @PathVariable UUID id, @RequestBody MenuCategoriesRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
