package com.pomato.notification.service;

import com.pomato.notification.entity.NotificationTemplates;
import com.pomato.notification.dto.request.NotificationTemplatesRequest;
import com.pomato.notification.dto.response.NotificationTemplatesResponse;
import com.pomato.notification.repository.NotificationTemplatesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class NotificationTemplatesService {
    private final NotificationTemplatesRepository repository;

    public NotificationTemplatesService(NotificationTemplatesRepository repository) {
        this.repository = repository;
    }

    public NotificationTemplatesResponse create(NotificationTemplatesRequest request) {
        NotificationTemplates entity = NotificationTemplates.builder()
                .templateName(request.templateName())
        .notificationType(request.notificationType())
        .channel(request.channel())
        .subjectTemplate(request.subjectTemplate())
        .bodyTemplate(request.bodyTemplate())
        .languageCode(request.languageCode())
        .isActive(request.isActive())
                .build();
        return toResponse(repository.save(entity));
    }

    public NotificationTemplatesResponse update(UUID id, NotificationTemplatesRequest request) {
        NotificationTemplates entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("NotificationTemplates not found: " + id));
        entity.setTemplateName(request.templateName());
entity.setNotificationType(request.notificationType());
entity.setChannel(request.channel());
entity.setSubjectTemplate(request.subjectTemplate());
entity.setBodyTemplate(request.bodyTemplate());
entity.setLanguageCode(request.languageCode());
entity.setIsActive(request.isActive());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public NotificationTemplatesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("NotificationTemplates not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<NotificationTemplatesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("NotificationTemplates not found: " + id);
        }
        repository.deleteById(id);
    }

    private NotificationTemplatesResponse toResponse(NotificationTemplates entity) {
        return new NotificationTemplatesResponse(
        entity.getTemplateId(),
        entity.getTemplateName(),
        entity.getNotificationType(),
        entity.getChannel(),
        entity.getSubjectTemplate(),
        entity.getBodyTemplate(),
        entity.getLanguageCode(),
        entity.getIsActive(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
