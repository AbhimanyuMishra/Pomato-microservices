package com.pomato.identity.service;

import com.pomato.identity.entity.LoginHistory;
import com.pomato.identity.dto.request.LoginHistoryRequest;
import com.pomato.identity.dto.response.LoginHistoryResponse;
import com.pomato.identity.repository.LoginHistoryRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LoginHistoryService {
    private final LoginHistoryRepository repository;

    public LoginHistoryService(LoginHistoryRepository repository) {
        this.repository = repository;
    }

    public LoginHistoryResponse create(LoginHistoryRequest request) {
        LoginHistory entity = LoginHistory.builder()
                .userId(request.userId())
        .loginMethod(request.loginMethod())
        .loginStatus(request.loginStatus())
        .failureReason(request.failureReason())
        .ipAddress(request.ipAddress())
        .userAgent(request.userAgent())
        .loggedInAt(request.loggedInAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public LoginHistoryResponse update(UUID id, LoginHistoryRequest request) {
        LoginHistory entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("LoginHistory not found: " + id));
        entity.setUserId(request.userId());
entity.setLoginMethod(request.loginMethod());
entity.setLoginStatus(request.loginStatus());
entity.setFailureReason(request.failureReason());
entity.setIpAddress(request.ipAddress());
entity.setUserAgent(request.userAgent());
entity.setLoggedInAt(request.loggedInAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public LoginHistoryResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("LoginHistory not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<LoginHistoryResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("LoginHistory not found: " + id);
        }
        repository.deleteById(id);
    }

    private LoginHistoryResponse toResponse(LoginHistory entity) {
        return new LoginHistoryResponse(
        entity.getLoginId(),
        entity.getUserId(),
        entity.getLoginMethod(),
        entity.getLoginStatus(),
        entity.getFailureReason(),
        entity.getIpAddress(),
        entity.getUserAgent(),
        entity.getLoggedInAt()
        );
    }
}
