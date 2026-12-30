package com.pomato.deliveryservice.dto.request;
        import com.pomato.deliveryservice.enums.AssignmentStatus;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryStatusHistoryRequest(
            UUID assignmentId,
        AssignmentStatus previousStatus,
        AssignmentStatus newStatus,
        UUID changedBy,
        String reason,
        Instant changedAt
        ) {}
