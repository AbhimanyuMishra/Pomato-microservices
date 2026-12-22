package com.pomato.controller;

import com.pomato.dto.request.UserRequestDto;
import com.pomato.dto.response.UserResponseDto;
import com.pomato.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/user")
@AllArgsConstructor

public class UsersController {
    private final UserService userService;


    @PostMapping("/sign-up")
    public ResponseEntity<UserResponseDto> userRegistration(@Valid @RequestBody UserRequestDto request){
     UserResponseDto response = userService.createUsers(request);
     return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
