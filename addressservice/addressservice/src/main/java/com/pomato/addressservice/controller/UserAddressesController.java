package com.pomato.addressservice.controller;

import com.pomato.addressservice.dto.request.UserAddressesRequest;
import com.pomato.addressservice.dto.response.UserAddressesResponse;
import com.pomato.addressservice.service.UserAddressesService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-addresses")
public class UserAddressesController {
    private final UserAddressesService service;

    public UserAddressesController(UserAddressesService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserAddressesResponse> create(@RequestBody UserAddressesRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<UserAddressesResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAddressesResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserAddressesResponse> update(
            @PathVariable UUID id, @RequestBody UserAddressesRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
