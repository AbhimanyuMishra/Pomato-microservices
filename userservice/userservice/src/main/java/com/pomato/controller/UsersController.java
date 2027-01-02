package com.pomato.controller;

import com.pomato.dto.request.UsersRequest;
import com.pomato.dto.response.UsersResponse;
import com.pomato.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/users")

public class UsersController {
    private final UserService service;

    @PostMapping
    public ResponseEntity<UsersResponse> create(@Validated @RequestBody UsersRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<UsersResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsersResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsersResponse> update(
            @PathVariable UUID id, @RequestBody UsersRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
