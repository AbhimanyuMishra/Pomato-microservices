package com.pomato.addressservice.service;

import com.pomato.addressservice.entity.UserAddresses;
import com.pomato.addressservice.dto.request.UserAddressesRequest;
import com.pomato.addressservice.dto.response.UserAddressesResponse;
import com.pomato.addressservice.repository.UserAddressesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserAddressesService {
    private final UserAddressesRepository repository;

    public UserAddressesService(UserAddressesRepository repository) {
        this.repository = repository;
    }

    public UserAddressesResponse create(UserAddressesRequest request) {
        UserAddresses entity = UserAddresses.builder()
                .userId(request.userId())
        .addressType(request.addressType())
        .label(request.label())
        .recipientName(request.recipientName())
        .recipientPhone(request.recipientPhone())
        .addressLine1(request.addressLine1())
        .addressLine2(request.addressLine2())
        .landmark(request.landmark())
        .locality(request.locality())
        .city(request.city())
        .state(request.state())
        .postalCode(request.postalCode())
        .countryCode(request.countryCode())
        .latitude(request.latitude())
        .longitude(request.longitude())
        .isDefault(request.isDefault())
        .addressStatus(request.addressStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    public UserAddressesResponse update(UUID id, UserAddressesRequest request) {
        UserAddresses entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("UserAddresses not found: " + id));
        entity.setUserId(request.userId());
entity.setAddressType(request.addressType());
entity.setLabel(request.label());
entity.setRecipientName(request.recipientName());
entity.setRecipientPhone(request.recipientPhone());
entity.setAddressLine1(request.addressLine1());
entity.setAddressLine2(request.addressLine2());
entity.setLandmark(request.landmark());
entity.setLocality(request.locality());
entity.setCity(request.city());
entity.setState(request.state());
entity.setPostalCode(request.postalCode());
entity.setCountryCode(request.countryCode());
entity.setLatitude(request.latitude());
entity.setLongitude(request.longitude());
entity.setIsDefault(request.isDefault());
entity.setAddressStatus(request.addressStatus());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UserAddressesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("UserAddresses not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UserAddressesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("UserAddresses not found: " + id);
        }
        repository.deleteById(id);
    }

    private UserAddressesResponse toResponse(UserAddresses entity) {
        return new UserAddressesResponse(
        entity.getAddressId(),
        entity.getUserId(),
        entity.getAddressType(),
        entity.getLabel(),
        entity.getRecipientName(),
        entity.getRecipientPhone(),
        entity.getAddressLine1(),
        entity.getAddressLine2(),
        entity.getLandmark(),
        entity.getLocality(),
        entity.getCity(),
        entity.getState(),
        entity.getPostalCode(),
        entity.getCountryCode(),
        entity.getLatitude(),
        entity.getLongitude(),
        entity.getIsDefault(),
        entity.getAddressStatus(),
        entity.getCreatedAt(),
        entity.getUpdatedAt(),
        entity.getVersion()
        );
    }
}
