package com.pomato.promotion.controller;

import com.pomato.promotion.dto.request.CouponsRequest;
import com.pomato.promotion.dto.response.CouponsResponse;
import com.pomato.promotion.service.CouponsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coupons")
public class CouponsController {
    private final CouponsService service;

    public CouponsController(CouponsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CouponsResponse> create(@RequestBody CouponsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CouponsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CouponsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CouponsResponse> update(
            @PathVariable UUID id, @RequestBody CouponsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
