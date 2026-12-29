package com.pomato.notification.service;

import com.pomato.notification.entity.NotificationPreferences;
import com.pomato.notification.dto.request.NotificationPreferencesRequest;
import com.pomato.notification.dto.response.NotificationPreferencesResponse;
import com.pomato.notification.repository.NotificationPreferencesRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NotificationPreferencesService {
    private final NotificationPreferencesRepository repository;

    public NotificationPreferencesService(NotificationPreferencesRepository repository) {
        this.repository = repository;
    }

    public NotificationPreferencesResponse create(NotificationPreferencesRequest request) {
        NotificationPreferences entity = NotificationPreferences.builder()
                .userId(request.userId())
        .channel(request.channel())
        .notificationType(request.notificationType())
        .isEnabled(request.isEnabled())
                .build();
        return toResponse(repository.save(entity));
    }

    public NotificationPreferencesResponse update(UUID id, NotificationPreferencesRequest request) {
        NotificationPreferences entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("NotificationPreferences not found: " + id));
        entity.setUserId(request.userId());
entity.setChannel(request.channel());
entity.setNotificationType(request.notificationType());
entity.setIsEnabled(request.isEnabled());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public NotificationPreferencesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("NotificationPreferences not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<NotificationPreferencesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("NotificationPreferences not found: " + id);
        }
        repository.deleteById(id);
    }

    private NotificationPreferencesResponse toResponse(NotificationPreferences entity) {
        return new NotificationPreferencesResponse(
        entity.getPreferenceId(),
        entity.getUserId(),
        entity.getChannel(),
        entity.getNotificationType(),
        entity.getIsEnabled(),
        entity.getUpdatedAt()
        );
    }
}
