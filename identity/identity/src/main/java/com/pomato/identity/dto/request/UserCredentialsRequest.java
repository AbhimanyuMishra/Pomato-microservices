package com.pomato.identity.dto.request;
        import com.pomato.identity.enums.CredentialStatus;
import java.time.Instant;
import java.util.UUID;
        public record UserCredentialsRequest(
            UUID userId,
        String email,
        String phone,
        CredentialStatus credentialStatus,
        Boolean emailVerified,
        Boolean phoneVerified,
        Instant passwordChangedAt,
        Integer failedLoginAttempts,
        Instant lockedUntil
        ) {}
