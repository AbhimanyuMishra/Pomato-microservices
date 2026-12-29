package com.pomato.cart.controller;

import com.pomato.cart.dto.request.CartsRequest;
import com.pomato.cart.dto.response.CartsResponse;
import com.pomato.cart.service.CartsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/carts")
public class CartsController {
    private final CartsService service;

    public CartsController(CartsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CartsResponse> create(@RequestBody CartsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CartsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartsResponse> update(
            @PathVariable UUID id, @RequestBody CartsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
