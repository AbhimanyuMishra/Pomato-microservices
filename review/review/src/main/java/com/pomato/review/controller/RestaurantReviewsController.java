package com.pomato.review.controller;

import com.pomato.review.dto.request.RestaurantReviewsRequest;
import com.pomato.review.dto.response.RestaurantReviewsResponse;
import com.pomato.review.service.RestaurantReviewsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/restaurant-reviews")
public class RestaurantReviewsController {
    private final RestaurantReviewsService service;

    public RestaurantReviewsController(RestaurantReviewsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RestaurantReviewsResponse> create(@RequestBody RestaurantReviewsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<RestaurantReviewsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantReviewsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantReviewsResponse> update(
            @PathVariable UUID id, @RequestBody RestaurantReviewsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
