package com.pomato.notification.service;

import com.pomato.notification.entity.NotificationDeliveryLogs;
import com.pomato.notification.dto.request.NotificationDeliveryLogsRequest;
import com.pomato.notification.dto.response.NotificationDeliveryLogsResponse;
import com.pomato.notification.repository.NotificationDeliveryLogsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NotificationDeliveryLogsService {
    private final NotificationDeliveryLogsRepository repository;

    public NotificationDeliveryLogsService(NotificationDeliveryLogsRepository repository) {
        this.repository = repository;
    }

    public NotificationDeliveryLogsResponse create(NotificationDeliveryLogsRequest request) {
        NotificationDeliveryLogs entity = NotificationDeliveryLogs.builder()
                .notificationId(request.notificationId())
        .provider(request.provider())
        .providerMessageId(request.providerMessageId())
        .deliveryStatus(request.deliveryStatus())
        .failureReason(request.failureReason())
        .retryCount(request.retryCount())
        .deliveredAt(request.deliveredAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public NotificationDeliveryLogsResponse update(UUID id, NotificationDeliveryLogsRequest request) {
        NotificationDeliveryLogs entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("NotificationDeliveryLogs not found: " + id));
        entity.setNotificationId(request.notificationId());
entity.setProvider(request.provider());
entity.setProviderMessageId(request.providerMessageId());
entity.setDeliveryStatus(request.deliveryStatus());
entity.setFailureReason(request.failureReason());
entity.setRetryCount(request.retryCount());
entity.setDeliveredAt(request.deliveredAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public NotificationDeliveryLogsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("NotificationDeliveryLogs not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<NotificationDeliveryLogsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("NotificationDeliveryLogs not found: " + id);
        }
        repository.deleteById(id);
    }

    private NotificationDeliveryLogsResponse toResponse(NotificationDeliveryLogs entity) {
        return new NotificationDeliveryLogsResponse(
        entity.getLogId(),
        entity.getNotificationId(),
        entity.getProvider(),
        entity.getProviderMessageId(),
        entity.getDeliveryStatus(),
        entity.getFailureReason(),
        entity.getRetryCount(),
        entity.getDeliveredAt(),
        entity.getCreatedAt()
        );
    }
}
