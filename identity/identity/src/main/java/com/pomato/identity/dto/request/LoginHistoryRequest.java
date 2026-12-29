package com.pomato.identity.dto.request;
        import com.pomato.identity.enums.LoginMethod;
import com.pomato.identity.enums.LoginStatus;
import java.time.Instant;
import java.util.UUID;
        public record LoginHistoryRequest(
            UUID userId,
        LoginMethod loginMethod,
        LoginStatus loginStatus,
        String failureReason,
        String ipAddress,
        String userAgent,
        Instant loggedInAt
        ) {}
