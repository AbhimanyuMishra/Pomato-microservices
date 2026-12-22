
package com.pomato.service;

import com.pomato.dto.request.UserRequestDto;
import com.pomato.dto.response.UserResponseDto;
import com.pomato.entity.Users;
import com.pomato.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponseDto createUsers(UserRequestDto request) {

        // 1. Check email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered.");
        }

        // 2. Check phone number
        if (userRepository.existsByPhoneNo(request.getPhoneNo())) {
            throw new RuntimeException("Phone number already registered.");
        }

        // 3. Convert DTO into Entity
        Users users = Users.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNo(request.getPhoneNo())
                .DateOfBirth(request.getDateOfBirth())

                // 4. Hash password
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        // 5. Save to database
        Users savedUser = userRepository.save(users);

        // 6. Convert Entity into Response DTO
        return UserResponseDto.builder()
                .userId(savedUser.getUserId())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .email(savedUser.getEmail())
                .phoneNo(savedUser.getPhoneNo())
                .dateOfBirth(savedUser.getDateOfBirth())
                .build();
    }
}
