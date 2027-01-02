package com.pomato.identity.controller;

import com.pomato.identity.dto.request.LoginHistoryRequest;
import com.pomato.identity.dto.request.RefreshTokensRequest;
import com.pomato.identity.dto.request.UserCredentialsRequest;
import com.pomato.identity.dto.request.UserSessionsRequest;
import com.pomato.identity.dto.response.LoginHistoryResponse;
import com.pomato.identity.dto.response.RefreshTokensResponse;
import com.pomato.identity.dto.response.UserCredentialsResponse;
import com.pomato.identity.dto.response.UserSessionsResponse;
import com.pomato.identity.service.LoginHistoryService;
import com.pomato.identity.service.RefreshTokensService;
import com.pomato.identity.service.UserCredentialsService;
import com.pomato.identity.service.UserSessionsService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/identity")
public class IdentityController {
    private final UserCredentialsService credentialsService;
    private final UserSessionsService sessionsService;
    private final RefreshTokensService refreshTokensService;
    private final LoginHistoryService loginHistoryService;

    public IdentityController(
            UserCredentialsService credentialsService,
            UserSessionsService sessionsService,
            RefreshTokensService refreshTokensService,
            LoginHistoryService loginHistoryService) {
        this.credentialsService = credentialsService;
        this.sessionsService = sessionsService;
        this.refreshTokensService = refreshTokensService;
        this.loginHistoryService = loginHistoryService;
    }

    @PostMapping("/credentials")
    public ResponseEntity<UserCredentialsResponse> createCredentials(
            @RequestBody UserCredentialsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(credentialsService.create(request));
    }

    @GetMapping("/credentials")
    public ResponseEntity<List<UserCredentialsResponse>> getCredentials() {
        return ResponseEntity.ok(credentialsService.getAll());
    }

    @GetMapping("/credentials/{id}")
    public ResponseEntity<UserCredentialsResponse> getCredentialsById(@PathVariable UUID id) {
        return ResponseEntity.ok(credentialsService.getById(id));
    }

    @PutMapping("/credentials/{id}")
    public ResponseEntity<UserCredentialsResponse> updateCredentials(
            @PathVariable UUID id, @RequestBody UserCredentialsRequest request) {
        return ResponseEntity.ok(credentialsService.update(id, request));
    }

    @DeleteMapping("/credentials/{id}")
    public ResponseEntity<Void> deleteCredentials(@PathVariable UUID id) {
        credentialsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/sessions")
    public ResponseEntity<UserSessionsResponse> createSession(@RequestBody UserSessionsRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionsService.create(request));
    }

    @GetMapping("/sessions")
    public ResponseEntity<List<UserSessionsResponse>> getSessions() {
        return ResponseEntity.ok(sessionsService.getAll());
    }

    @GetMapping("/sessions/{id}")
    public ResponseEntity<UserSessionsResponse> getSessionById(@PathVariable UUID id) {
        return ResponseEntity.ok(sessionsService.getById(id));
    }

    @PutMapping("/sessions/{id}")
    public ResponseEntity<UserSessionsResponse> updateSession(
            @PathVariable UUID id, @RequestBody UserSessionsRequest request) {
        return ResponseEntity.ok(sessionsService.update(id, request));
    }

    @DeleteMapping("/sessions/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable UUID id) {
        sessionsService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/refresh-tokens")
    public ResponseEntity<RefreshTokensResponse> createRefreshToken(
            @RequestBody RefreshTokensRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(refreshTokensService.create(request));
    }

    @GetMapping("/refresh-tokens")
    public ResponseEntity<List<RefreshTokensResponse>> getRefreshTokens() {
        return ResponseEntity.ok(refreshTokensService.getAll());
    }

    @GetMapping("/refresh-tokens/{id}")
    public ResponseEntity<RefreshTokensResponse> getRefreshTokenById(@PathVariable UUID id) {
        return ResponseEntity.ok(refreshTokensService.getById(id));
    }

    @PutMapping("/refresh-tokens/{id}")
    public ResponseEntity<RefreshTokensResponse> updateRefreshToken(
            @PathVariable UUID id, @RequestBody RefreshTokensRequest request) {
        return ResponseEntity.ok(refreshTokensService.update(id, request));
    }

    @DeleteMapping("/refresh-tokens/{id}")
    public ResponseEntity<Void> deleteRefreshToken(@PathVariable UUID id) {
        refreshTokensService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login-history")
    public ResponseEntity<LoginHistoryResponse> createLoginHistory(
            @RequestBody LoginHistoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loginHistoryService.create(request));
    }

    @GetMapping("/login-history")
    public ResponseEntity<List<LoginHistoryResponse>> getLoginHistory() {
        return ResponseEntity.ok(loginHistoryService.getAll());
    }

    @GetMapping("/login-history/{id}")
    public ResponseEntity<LoginHistoryResponse> getLoginHistoryById(@PathVariable UUID id) {
        return ResponseEntity.ok(loginHistoryService.getById(id));
    }

    @PutMapping("/login-history/{id}")
    public ResponseEntity<LoginHistoryResponse> updateLoginHistory(
            @PathVariable UUID id, @RequestBody LoginHistoryRequest request) {
        return ResponseEntity.ok(loginHistoryService.update(id, request));
    }

    @DeleteMapping("/login-history/{id}")
    public ResponseEntity<Void> deleteLoginHistory(@PathVariable UUID id) {
        loginHistoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
