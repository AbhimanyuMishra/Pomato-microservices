package com.pomato.notification.controller;

import com.pomato.notification.dto.request.NotificationTemplatesRequest;
import com.pomato.notification.dto.response.NotificationTemplatesResponse;
import com.pomato.notification.service.NotificationTemplatesService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notification-templates")
public class NotificationTemplatesController {
    private final NotificationTemplatesService service;

    public NotificationTemplatesController(NotificationTemplatesService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NotificationTemplatesResponse> create(@RequestBody NotificationTemplatesRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<NotificationTemplatesResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationTemplatesResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotificationTemplatesResponse> update(
            @PathVariable UUID id, @RequestBody NotificationTemplatesRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
