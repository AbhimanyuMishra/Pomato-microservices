package com.pomato.deliveryservice.dto.request;
        import com.pomato.deliveryservice.enums.AgentAvailabilityStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryAgentAvailabilityRequest(
            UUID agentId,
        AgentAvailabilityStatus availabilityStatus,
        BigDecimal latitude,
        BigDecimal longitude,
        Instant startedAt,
        Instant endedAt
        ) {}
