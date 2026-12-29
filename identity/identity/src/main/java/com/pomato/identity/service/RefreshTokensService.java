package com.pomato.identity.service;

import com.pomato.identity.entity.RefreshTokens;
import com.pomato.identity.dto.request.RefreshTokensRequest;
import com.pomato.identity.dto.response.RefreshTokensResponse;
import com.pomato.identity.repository.RefreshTokensRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RefreshTokensService {
    private final RefreshTokensRepository repository;

    public RefreshTokensService(RefreshTokensRepository repository) {
        this.repository = repository;
    }

    public RefreshTokensResponse create(RefreshTokensRequest request) {
        RefreshTokens entity = RefreshTokens.builder()
                .userId(request.userId())
        .tokenFamilyId(request.tokenFamilyId())
        .expiresAt(request.expiresAt())
        .revokedAt(request.revokedAt())
        .replacedByTokenId(request.replacedByTokenId())
        .deviceInfo(request.deviceInfo())
        .ipAddress(request.ipAddress())
                .build();
        return toResponse(repository.save(entity));
    }

    public RefreshTokensResponse update(UUID id, RefreshTokensRequest request) {
        RefreshTokens entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RefreshTokens not found: " + id));
        entity.setUserId(request.userId());
entity.setTokenFamilyId(request.tokenFamilyId());
entity.setExpiresAt(request.expiresAt());
entity.setRevokedAt(request.revokedAt());
entity.setReplacedByTokenId(request.replacedByTokenId());
entity.setDeviceInfo(request.deviceInfo());
entity.setIpAddress(request.ipAddress());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RefreshTokensResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RefreshTokens not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RefreshTokensResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RefreshTokens not found: " + id);
        }
        repository.deleteById(id);
    }

    private RefreshTokensResponse toResponse(RefreshTokens entity) {
        return new RefreshTokensResponse(
        entity.getTokenId(),
        entity.getUserId(),
        entity.getTokenFamilyId(),
        entity.getExpiresAt(),
        entity.getRevokedAt(),
        entity.getReplacedByTokenId(),
        entity.getDeviceInfo(),
        entity.getIpAddress(),
        entity.getCreatedAt()
        );
    }
}
