package com.pomato.deliveryservice.dto.response;
        import com.pomato.deliveryservice.enums.AgentVerificationStatus;
import com.pomato.deliveryservice.enums.DeliveryDocumentType;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
        public record DeliveryAgentDocumentsResponse(
            UUID documentId,
        UUID agentId,
        DeliveryDocumentType documentType,
        String documentNumber,
        String documentUrl,
        AgentVerificationStatus verificationStatus,
        Instant verifiedAt,
        LocalDate expiryDate,
        Instant createdAt
        ) {}
