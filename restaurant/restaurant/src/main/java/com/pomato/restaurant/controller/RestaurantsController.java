package com.pomato.restaurant.controller;

import com.pomato.restaurant.dto.request.RestaurantsRequest;
import com.pomato.restaurant.dto.response.RestaurantsResponse;
import com.pomato.restaurant.service.RestaurantsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurants")
public class RestaurantsController {
    private final RestaurantsService service;

    public RestaurantsController(RestaurantsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RestaurantsResponse> create(@RequestBody RestaurantsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<RestaurantsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantsResponse> update(
            @PathVariable UUID id, @RequestBody RestaurantsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
