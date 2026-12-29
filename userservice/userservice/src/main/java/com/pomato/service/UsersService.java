package com.pomato.userservice.service;

import com.pomato.userservice.entity.Users;
import com.pomato.userservice.dto.request.UsersRequest;
import com.pomato.userservice.dto.response.UsersResponse;
import com.pomato.userservice.repository.UsersRepository;
import java.util.List;
import java.util.UUID;
import java.time.Instant;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UsersService {
    private final UsersRepository repository;

    public UsersService(UsersRepository repository) {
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
        .accountStatus(request.accountStatus())
        .emailVerified(request.emailVerified())
        .phoneVerified(request.phoneVerified())
                .build();
        return toResponse(repository.save(entity));
    }

    public UsersResponse update(UUID id, UsersRequest request) {
        Users entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Users not found: " + id));
        entity.setFirstName(request.firstName());
entity.setLastName(request.lastName());
entity.setEmail(request.email());
entity.setPhone(request.phone());
entity.setDob(request.dob());
entity.setGender(request.gender());
entity.setProfileImageUrl(request.profileImageUrl());
entity.setAccountStatus(request.accountStatus());
entity.setEmailVerified(request.emailVerified());
entity.setPhoneVerified(request.phoneVerified());
        return toResponse(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public UsersResponse getById(UUID id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NoSuchElementException("Users not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<UsersResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Users not found: " + id);
        }
        repository.deleteById(id);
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
