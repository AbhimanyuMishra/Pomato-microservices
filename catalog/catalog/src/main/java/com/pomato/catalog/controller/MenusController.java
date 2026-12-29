package com.pomato.catalog.controller;

import com.pomato.catalog.dto.request.MenusRequest;
import com.pomato.catalog.dto.response.MenusResponse;
import com.pomato.catalog.service.MenusService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/menus")
public class MenusController {
    private final MenusService service;

    public MenusController(MenusService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<MenusResponse> create(@RequestBody MenusRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<MenusResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenusResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenusResponse> update(
            @PathVariable UUID id, @RequestBody MenusRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
