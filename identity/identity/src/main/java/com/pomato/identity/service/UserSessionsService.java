package com.pomato.identity.service;

import com.pomato.identity.entity.UserSessions;
import com.pomato.identity.dto.request.UserSessionsRequest;
import com.pomato.identity.dto.response.UserSessionsResponse;
import com.pomato.identity.repository.UserSessionsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserSessionsService {
    private final UserSessionsRepository repository;

    public UserSessionsService(UserSessionsRepository repository) {
        this.repository = repository;
    }

    public UserSessionsResponse create(UserSessionsRequest request) {
        UserSessions entity = UserSessions.builder()
                .userId(request.userId())
        .deviceName(request.deviceName())
        .deviceType(request.deviceType())
        .ipAddress(request.ipAddress())
        .userAgent(request.userAgent())
        .sessionStatus(request.sessionStatus())
        .lastActiveAt(request.lastActiveAt())
        .expiresAt(request.expiresAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserSessionsResponse update(UUID id, UserSessionsRequest request) {
        UserSessions entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserSessions not found: " + id));
        entity.setUserId(request.userId());
entity.setDeviceName(request.deviceName());
entity.setDeviceType(request.deviceType());
entity.setIpAddress(request.ipAddress());
entity.setUserAgent(request.userAgent());
entity.setSessionStatus(request.sessionStatus());
entity.setLastActiveAt(request.lastActiveAt());
entity.setExpiresAt(request.expiresAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserSessionsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserSessions not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserSessionsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserSessions not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserSessionsResponse toResponse(UserSessions entity) {
        return new UserSessionsResponse(
        entity.getSessionId(),
        entity.getUserId(),
        entity.getDeviceName(),
        entity.getDeviceType(),
        entity.getIpAddress(),
        entity.getUserAgent(),
        entity.getSessionStatus(),
        entity.getLastActiveAt(),
        entity.getExpiresAt(),
        entity.getCreatedAt()
        );
    }
}
