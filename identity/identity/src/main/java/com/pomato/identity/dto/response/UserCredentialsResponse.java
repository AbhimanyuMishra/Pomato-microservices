package com.pomato.identity.dto.response;
        import com.pomato.identity.enums.CredentialStatus;
import java.time.Instant;
import java.util.UUID;
        public record UserCredentialsResponse(
            UUID credentialId,
        UUID userId,
        String email,
        String phone,
        CredentialStatus credentialStatus,
        Boolean emailVerified,
        Boolean phoneVerified,
        Instant passwordChangedAt,
        Integer failedLoginAttempts,
        Instant lockedUntil,
        Instant createdAt,
        Instant updatedAt
        ) {}
