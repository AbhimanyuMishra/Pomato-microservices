package com.pomato.orderservice.service;

import com.pomato.orderservice.entity.OrderAddressSnapshots;
import com.pomato.orderservice.dto.request.OrderAddressSnapshotsRequest;
import com.pomato.orderservice.dto.response.OrderAddressSnapshotsResponse;
import com.pomato.orderservice.repository.OrderAddressSnapshotsRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderAddressSnapshotsService {
    private final OrderAddressSnapshotsRepository repository;

    public OrderAddressSnapshotsService(OrderAddressSnapshotsRepository repository) {
        this.repository = repository;
    }

    public OrderAddressSnapshotsResponse create(OrderAddressSnapshotsRequest request) {
        OrderAddressSnapshots entity = OrderAddressSnapshots.builder()
                .orderId(request.orderId())
        .addressType(request.addressType())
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
                .build();
        return toResponse(repository.save(entity));
    }

    public OrderAddressSnapshotsResponse update(UUID id, OrderAddressSnapshotsRequest request) {
        OrderAddressSnapshots entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("OrderAddressSnapshots not found: " + id));
        entity.setOrderId(request.orderId());
entity.setAddressType(request.addressType());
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
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public OrderAddressSnapshotsResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("OrderAddressSnapshots not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<OrderAddressSnapshotsResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("OrderAddressSnapshots not found: " + id);
        }
        repository.deleteById(id);
    }

    private OrderAddressSnapshotsResponse toResponse(OrderAddressSnapshots entity) {
        return new OrderAddressSnapshotsResponse(
        entity.getSnapshotId(),
        entity.getOrderId(),
        entity.getAddressType(),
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
        entity.getLongitude()
        );
    }
}
