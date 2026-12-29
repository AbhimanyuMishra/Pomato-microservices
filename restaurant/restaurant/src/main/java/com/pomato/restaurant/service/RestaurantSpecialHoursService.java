package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantSpecialHours;
import com.pomato.restaurant.dto.request.RestaurantSpecialHoursRequest;
import com.pomato.restaurant.dto.response.RestaurantSpecialHoursResponse;
import com.pomato.restaurant.repository.RestaurantSpecialHoursRepository;
import java.util.List;
import java.util.UUID;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantSpecialHoursService {
    private final RestaurantSpecialHoursRepository repository;

    public RestaurantSpecialHoursService(RestaurantSpecialHoursRepository repository) {
        this.repository = repository;
    }

    public RestaurantSpecialHoursResponse create(RestaurantSpecialHoursRequest request) {
        RestaurantSpecialHours entity = RestaurantSpecialHours.builder()
                .branchId(request.branchId())
        .specialDate(request.specialDate())
        .openingTime(request.openingTime())
        .closingTime(request.closingTime())
        .isClosed(request.isClosed())
        .reason(request.reason())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantSpecialHoursResponse update(UUID id, RestaurantSpecialHoursRequest request) {
        RestaurantSpecialHours entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantSpecialHours not found: " + id));
        entity.setBranchId(request.branchId());
entity.setSpecialDate(request.specialDate());
entity.setOpeningTime(request.openingTime());
entity.setClosingTime(request.closingTime());
entity.setIsClosed(request.isClosed());
entity.setReason(request.reason());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantSpecialHoursResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantSpecialHours not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantSpecialHoursResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantSpecialHours not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantSpecialHoursResponse toResponse(RestaurantSpecialHours entity) {
        return new RestaurantSpecialHoursResponse(
        entity.getSpecialHoursId(),
        entity.getBranchId(),
        entity.getSpecialDate(),
        entity.getOpeningTime(),
        entity.getClosingTime(),
        entity.getIsClosed(),
        entity.getReason()
        );
    }
}
