package com.pomato.userservice.service;

import com.pomato.userservice.entity.UserPreferences;
import com.pomato.userservice.dto.request.UserPreferencesRequest;
import com.pomato.userservice.dto.response.UserPreferencesResponse;
import com.pomato.userservice.repository.UserPreferencesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserPreferencesService {
    private final UserPreferencesRepository repository;

    public UserPreferencesService(UserPreferencesRepository repository) {
        this.repository = repository;
    }

    public UserPreferencesResponse create(UserPreferencesRequest request) {
        UserPreferences entity = UserPreferences.builder()
                .userId(request.userId())
        .preferredLanguage(request.preferredLanguage())
        .preferredCurrency(request.preferredCurrency())
        .vegetarianPreference(request.vegetarianPreference())
        .marketingNotifications(request.marketingNotifications())
        .orderNotifications(request.orderNotifications())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserPreferencesResponse update(UUID id, UserPreferencesRequest request) {
        UserPreferences entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserPreferences not found: " + id));
        entity.setUserId(request.userId());
entity.setPreferredLanguage(request.preferredLanguage());
entity.setPreferredCurrency(request.preferredCurrency());
entity.setVegetarianPreference(request.vegetarianPreference());
entity.setMarketingNotifications(request.marketingNotifications());
entity.setOrderNotifications(request.orderNotifications());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserPreferencesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserPreferences not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserPreferencesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserPreferences not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserPreferencesResponse toResponse(UserPreferences entity) {
        return new UserPreferencesResponse(
        entity.getPreferenceId(),
        entity.getUserId(),
        entity.getPreferredLanguage(),
        entity.getPreferredCurrency(),
        entity.getVegetarianPreference(),
        entity.getMarketingNotifications(),
        entity.getOrderNotifications(),
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
