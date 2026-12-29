package com.pomato.restaurant.controller;

import com.pomato.restaurant.dto.request.RestaurantBranchesRequest;
import com.pomato.restaurant.dto.response.RestaurantBranchesResponse;
import com.pomato.restaurant.service.RestaurantBranchesService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurant-branches")
public class RestaurantBranchesController {
    private final RestaurantBranchesService service;

    public RestaurantBranchesController(RestaurantBranchesService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RestaurantBranchesResponse> create(@RequestBody RestaurantBranchesRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<RestaurantBranchesResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantBranchesResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantBranchesResponse> update(
            @PathVariable UUID id, @RequestBody RestaurantBranchesRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
