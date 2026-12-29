package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantAddresses;
import com.pomato.restaurant.dto.request.RestaurantAddressesRequest;
import com.pomato.restaurant.dto.response.RestaurantAddressesResponse;
import com.pomato.restaurant.repository.RestaurantAddressesRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantAddressesService {
    private final RestaurantAddressesRepository repository;

    public RestaurantAddressesService(RestaurantAddressesRepository repository) {
        this.repository = repository;
    }

    public RestaurantAddressesResponse create(RestaurantAddressesRequest request) {
        RestaurantAddresses entity = RestaurantAddresses.builder()
                .branchId(request.branchId())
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
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantAddressesResponse update(UUID id, RestaurantAddressesRequest request) {
        RestaurantAddresses entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantAddresses not found: " + id));
        entity.setBranchId(request.branchId());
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
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantAddressesResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantAddresses not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantAddressesResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantAddresses not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantAddressesResponse toResponse(RestaurantAddresses entity) {
        return new RestaurantAddressesResponse(
        entity.getAddressId(),
        entity.getBranchId(),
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
        entity.getCreatedAt(),
        entity.getUpdatedAt()
        );
    }
}
