package com.pomato.deliveryservice.dto.request;
        import com.pomato.delivery.enums.AssignmentStatus;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryAssignmentsRequest(
            UUID orderId,
        UUID agentId,
        AssignmentStatus assignmentStatus,
        Instant assignedAt,
        Instant acceptedAt,
        Instant rejectedAt,
        Instant pickedUpAt,
        Instant deliveredAt,
        String rejectionReason
        ) {}
