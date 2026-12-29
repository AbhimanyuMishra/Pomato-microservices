package com.pomato.restaurant.dto.request;
        import com.pomato.restaurant.enums.DocumentType;
import com.pomato.restaurant.enums.DocumentVerificationStatus;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
        public record RestaurantDocumentsRequest(
            UUID restaurantId,
        UUID branchId,
        DocumentType documentType,
        String documentNumber,
        String documentUrl,
        DocumentVerificationStatus verificationStatus,
        UUID verifiedBy,
        Instant verifiedAt,
        LocalDate expiryDate
        ) {}
