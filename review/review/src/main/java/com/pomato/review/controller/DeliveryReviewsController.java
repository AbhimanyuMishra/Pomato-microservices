package com.pomato.review.controller;

import com.pomato.review.dto.request.DeliveryReviewsRequest;
import com.pomato.review.dto.response.DeliveryReviewsResponse;
import com.pomato.review.service.DeliveryReviewsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/delivery-reviews")
public class DeliveryReviewsController {
    private final DeliveryReviewsService service;

    public DeliveryReviewsController(DeliveryReviewsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeliveryReviewsResponse> create(@RequestBody DeliveryReviewsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DeliveryReviewsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryReviewsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryReviewsResponse> update(
            @PathVariable UUID id, @RequestBody DeliveryReviewsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
