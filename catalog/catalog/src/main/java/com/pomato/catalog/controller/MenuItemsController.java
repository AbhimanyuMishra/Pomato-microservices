package com.pomato.catalog.controller;

import com.pomato.catalog.dto.request.MenuItemsRequest;
import com.pomato.catalog.dto.response.MenuItemsResponse;
import com.pomato.catalog.service.MenuItemsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/menu-items")
public class MenuItemsController {
    private final MenuItemsService service;

    public MenuItemsController(MenuItemsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MenuItemsResponse> create(@RequestBody MenuItemsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<MenuItemsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItemsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItemsResponse> update(
            @PathVariable UUID id, @RequestBody MenuItemsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
