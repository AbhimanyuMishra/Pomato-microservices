package com.pomato.promotion.controller;

import com.pomato.promotion.dto.request.PromotionCampaignsRequest;
import com.pomato.promotion.dto.response.PromotionCampaignsResponse;
import com.pomato.promotion.service.PromotionCampaignsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/promotion-campaigns")
public class PromotionCampaignsController {
    private final PromotionCampaignsService service;

    public PromotionCampaignsController(PromotionCampaignsService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PromotionCampaignsResponse> create(@RequestBody PromotionCampaignsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<PromotionCampaignsResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PromotionCampaignsResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromotionCampaignsResponse> update(
            @PathVariable UUID id, @RequestBody PromotionCampaignsRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
