package com.pomato.deliveryservice.dto.response;
        import com.pomato.deliveryservice.enums.AssignmentStatus;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryAssignmentsResponse(
            UUID assignmentId,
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
