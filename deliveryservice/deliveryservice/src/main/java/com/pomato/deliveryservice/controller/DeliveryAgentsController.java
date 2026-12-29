package com.pomato.deliveryservice.controller;

import com.pomato.deliveryservice.dto.request.DeliveryAgentsRequest;
import com.pomato.deliveryservice.dto.response.DeliveryAgentsResponse;
import com.pomato.deliveryservice.service.DeliveryAgentsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/delivery-agents")
public class DeliveryAgentsController {
    private final DeliveryAgentsService service;

    public DeliveryAgentsController(DeliveryAgentsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DeliveryAgentsResponse> create(@RequestBody DeliveryAgentsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DeliveryAgentsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAgentsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryAgentsResponse> update(
            @PathVariable UUID id, @RequestBody DeliveryAgentsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
