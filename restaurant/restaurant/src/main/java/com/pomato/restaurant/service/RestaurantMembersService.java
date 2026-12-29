package com.pomato.restaurant.service;

import com.pomato.restaurant.entity.RestaurantMembers;
import com.pomato.restaurant.dto.request.RestaurantMembersRequest;
import com.pomato.restaurant.dto.response.RestaurantMembersResponse;
import com.pomato.restaurant.repository.RestaurantMembersRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RestaurantMembersService {
    private final RestaurantMembersRepository repository;

    public RestaurantMembersService(RestaurantMembersRepository repository) {
        this.repository = repository;
    }

    public RestaurantMembersResponse create(RestaurantMembersRequest request) {
        RestaurantMembers entity = RestaurantMembers.builder()
                .restaurantId(request.restaurantId())
        .userId(request.userId())
        .membershipRole(request.membershipRole())
        .membershipStatus(request.membershipStatus())
        .invitedBy(request.invitedBy())
        .joinedAt(request.joinedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    public RestaurantMembersResponse update(UUID id, RestaurantMembersRequest request) {
        RestaurantMembers entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("RestaurantMembers not found: " + id));
        entity.setRestaurantId(request.restaurantId());
entity.setUserId(request.userId());
entity.setMembershipRole(request.membershipRole());
entity.setMembershipStatus(request.membershipStatus());
entity.setInvitedBy(request.invitedBy());
entity.setJoinedAt(request.joinedAt());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public RestaurantMembersResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("RestaurantMembers not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<RestaurantMembersResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("RestaurantMembers not found: " + id);
        }
        repository.deleteById(id);
    }

    private RestaurantMembersResponse toResponse(RestaurantMembers entity) {
        return new RestaurantMembersResponse(
        entity.getMembershipId(),
        entity.getRestaurantId(),
        entity.getUserId(),
        entity.getMembershipRole(),
        entity.getMembershipStatus(),
        entity.getInvitedBy(),
        entity.getJoinedAt(),
        entity.getCreatedAt()
        );
    }
}
