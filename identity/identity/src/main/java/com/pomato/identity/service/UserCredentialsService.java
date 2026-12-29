package com.pomato.identity.service;

import com.pomato.identity.entity.UserCredentials;
import com.pomato.identity.dto.request.UserCredentialsRequest;
import com.pomato.identity.dto.response.UserCredentialsResponse;
import com.pomato.identity.repository.UserCredentialsRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserCredentialsService {
    private final UserCredentialsRepository repository;

    public UserCredentialsService(UserCredentialsRepository repository) {
        this.repository = repository;
    }

    public UserCredentialsResponse create(UserCredentialsRequest request) {
        UserCredentials entity = UserCredentials.builder()
                .userId(request.userId())
        .email(request.email())
        .phone(request.phone())
        .credentialStatus(request.credentialStatus())
        .emailVerified(request.emailVerified())
        .phoneVerified(request.phoneVerified())
        .passwordChangedAt(request.passwordChangedAt())
        .failedLoginAttempts(request.failedLoginAttempts())
        .lockedUntil(request.lockedUntil())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserCredentialsResponse update(UUID id, UserCredentialsRequest request) {
        UserCredentials entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserCredentials not found: " + id));
        entity.setUserId(request.userId());
entity.setEmail(request.email());
entity.setPhone(request.phone());
entity.setCredentialStatus(request.credentialStatus());
entity.setEmailVerified(request.emailVerified());
entity.setPhoneVerified(request.phoneVerified());
entity.setPasswordChangedAt(request.passwordChangedAt());
entity.setFailedLoginAttempts(request.failedLoginAttempts());
entity.setLockedUntil(request.lockedUntil());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserCredentialsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserCredentials not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserCredentialsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserCredentials not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserCredentialsResponse toResponse(UserCredentials entity) {
        return new UserCredentialsResponse(
        entity.getCredentialId(),
        entity.getUserId(),
        entity.getEmail(),
        entity.getPhone(),
        entity.getCredentialStatus(),
        entity.getEmailVerified(),
        entity.getPhoneVerified(),
        entity.getPasswordChangedAt(),
        entity.getFailedLoginAttempts(),
        entity.getLockedUntil(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
