package com.pomato.notification.service;

import com.pomato.notification.entity.Notifications;
import com.pomato.notification.dto.request.NotificationsRequest;
import com.pomato.notification.dto.response.NotificationsResponse;
import com.pomato.notification.repository.NotificationsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NotificationsService {
    private final NotificationsRepository repository;

    public NotificationsService(NotificationsRepository repository) {
        this.repository = repository;
    }

    public NotificationsResponse create(NotificationsRequest request) {
        Notifications entity = Notifications.builder()
                .userId(request.userId())
        .notificationType(request.notificationType())
        .channel(request.channel())
        .title(request.title())
        .message(request.message())
        .referenceId(request.referenceId())
        .referenceType(request.referenceType())
        .notificationStatus(request.notificationStatus())
        .scheduledAt(request.scheduledAt())
        .sentAt(request.sentAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public NotificationsResponse update(UUID id, NotificationsRequest request) {
        Notifications entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Notifications not found: " + id));
        entity.setUserId(request.userId());
entity.setNotificationType(request.notificationType());
entity.setChannel(request.channel());
entity.setTitle(request.title());
entity.setMessage(request.message());
entity.setReferenceId(request.referenceId());
entity.setReferenceType(request.referenceType());
entity.setNotificationStatus(request.notificationStatus());
entity.setScheduledAt(request.scheduledAt());
entity.setSentAt(request.sentAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public NotificationsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Notifications not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<NotificationsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Notifications not found: " + id);
        }
        repository.deleteById(id);
    }

    private NotificationsResponse toResponse(Notifications entity) {
        return new NotificationsResponse(
        entity.getNotificationId(),
        entity.getUserId(),
        entity.getNotificationType(),
        entity.getChannel(),
        entity.getTitle(),
        entity.getMessage(),
        entity.getReferenceId(),
        entity.getReferenceType(),
        entity.getNotificationStatus(),
        entity.getScheduledAt(),
        entity.getSentAt(),
        entity.getCreatedAt()
        );
    }
}
