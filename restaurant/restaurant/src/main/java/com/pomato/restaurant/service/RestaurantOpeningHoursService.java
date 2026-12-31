package com.pomato.restaurant.service;

import com.pomato.restaurant.dto.request.RestaurantOpeningHoursRequest;
import com.pomato.restaurant.dto.response.RestaurantOpeningHoursResponse;
import com.pomato.restaurant.entity.RestaurantOpeningHours;
import com.pomato.restaurant.repository.RestaurantOpeningHoursRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@Transactional
public class RestaurantOpeningHoursService {
    private final RestaurantOpeningHoursRepository repository;

    public RestaurantOpeningHoursService(RestaurantOpeningHoursRepository repository) {
        this.repository = repository;
    }

    public RestaurantOpeningHoursResponse create(RestaurantOpeningHoursRequest request) {
        RestaurantOpeningHours entity = RestaurantOpeningHours.builder()
                .branchId(request.branchId())
        .dayOfWeek(request.dayOfWeek())
        .openingTime(request.openingTime())
        .closingTime(request.closingTime())
        .closesNextDay(request.closesNextDay())
        .isClosed(request.isClosed())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantOpeningHoursResponse update(UUID id, RestaurantOpeningHoursRequest request) {
        RestaurantOpeningHours entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantOpeningHours not found: " + id));
        entity.setBranchId(request.branchId());
entity.setDayOfWeek(request.dayOfWeek());
entity.setOpeningTime(request.openingTime());
entity.setClosingTime(request.closingTime());
entity.setClosesNextDay(request.closesNextDay());
entity.setIsClosed(request.isClosed());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantOpeningHoursResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantOpeningHours not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantOpeningHoursResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantOpeningHours not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantOpeningHoursResponse toResponse(RestaurantOpeningHours entity) {
        return new RestaurantOpeningHoursResponse(
        entity.getOpeningHoursId(),
        entity.getBranchId(),
        entity.getDayOfWeek(),
        entity.getOpeningTime(),
        entity.getClosingTime(),
        entity.getClosesNextDay(),
        entity.getIsClosed()
        );
    }
}
