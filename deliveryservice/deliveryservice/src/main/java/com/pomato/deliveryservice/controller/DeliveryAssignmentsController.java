package com.pomato.deliveryservice.controller;

import com.pomato.deliveryservice.dto.request.DeliveryAssignmentsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAssignmentsResponse;
import com.pomato.deliveryservice.service.DeliveryAssignmentsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/delivery-assignments")
public class DeliveryAssignmentsController {
    private final DeliveryAssignmentsService service;

    public DeliveryAssignmentsController(DeliveryAssignmentsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeliveryAssignmentsResponse> create(@RequestBody DeliveryAssignmentsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DeliveryAssignmentsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAssignmentsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryAssignmentsResponse> update(
            @PathVariable UUID id, @RequestBody DeliveryAssignmentsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
