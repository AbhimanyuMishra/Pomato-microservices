package com.pomato.service;

import com.pomato.dto.request.UsersRequest;
import com.pomato.dto.response.UsersResponse;
import com.pomato.entity.Users;
import com.pomato.enums.AccountStatus;
import com.pomato.message.event.UserCreatedEvent;
import com.pomato.repository.UsersRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@Transactional
public class UserService {

    private static final Logger log =
            LoggerFactory.getLogger(UserService.class);

    private final UsersRepository repository;


    public UserService(
            UsersRepository repository

    ) {
        this.repository = repository;

    }

    public UsersResponse create(UsersRequest request) {

        Users entity = Users.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phone(request.phone())
                .dob(request.dob())
                .gender(request.gender())
                .profileImageUrl(request.profileImageUrl())
                .accountStatus(AccountStatus.PENDING_VERIFICATION)
                .emailVerified(false)
                .phoneVerified(false)
                .build();

        Users savedUser = repository.save(entity);

        UserCreatedEvent event = new UserCreatedEvent(
                UUID.randomUUID(),
                "USER_CREATED",
                1,
                savedUser.getUserId(),
                savedUser.getAccountStatus().name(),
                Instant.now()
        );



        log.info(
                "Created user. userId={}, accountStatus={}",
                savedUser.getUserId(),
                savedUser.getAccountStatus()
        );

        return toResponse(savedUser);
    }

    public UsersResponse update(UUID id, UsersRequest request) {

        Users entity = repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Users not found: " + id
                        )
                );

        entity.setFirstName(request.firstName());
        entity.setLastName(request.lastName());
        entity.setEmail(request.email());
        entity.setPhone(request.phone());
        entity.setDob(request.dob());
        entity.setGender(request.gender());
        entity.setProfileImageUrl(request.profileImageUrl());

        Users updatedUser = repository.save(entity);

        log.info("Updated user profile. userId={}", id);

        return toResponse(updatedUser);
    }

    @Transactional(readOnly = true)
    public UsersResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Users not found: " + id
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<UsersResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void delete(UUID id) {
        Users entity = repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Users not found: " + id
                        )
                );

        // This is a hard delete in the current domain model.
        // A production lifecycle should publish USER_DELETED through
        // an outbox and apply the agreed retention/anonymization policy.
        repository.delete(entity);
        log.warn("Deleted user. userId={}", id);
    }

    private UsersResponse toResponse(Users entity) {
        return new UsersResponse(
                entity.getUserId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPhone(),
                entity.getDob(),
                entity.getGender(),
                entity.getProfileImageUrl(),
                entity.getAccountStatus(),
                entity.getEmailVerified(),
                entity.getPhoneVerified(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getVersion()
        );
    }
}
