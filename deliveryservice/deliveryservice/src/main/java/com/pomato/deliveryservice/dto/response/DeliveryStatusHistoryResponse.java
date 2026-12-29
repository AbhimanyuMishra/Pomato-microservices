package com.pomato.deliveryservice.dto.response;
        import com.pomato.delivery.enums.AssignmentStatus;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryStatusHistoryResponse(
            UUID historyId,
        UUID assignmentId,
        AssignmentStatus previousStatus,
        AssignmentStatus newStatus,
        UUID changedBy,
        String reason,
        Instant changedAt
        ) {}
