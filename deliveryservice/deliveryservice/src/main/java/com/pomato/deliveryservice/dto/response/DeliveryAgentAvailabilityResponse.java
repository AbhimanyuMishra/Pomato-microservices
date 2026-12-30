package com.pomato.deliveryservice.dto.response;
        import com.pomato.deliveryservice.enums.AgentAvailabilityStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryAgentAvailabilityResponse(
            UUID availabilityId,
        UUID agentId,
        AgentAvailabilityStatus availabilityStatus,
        BigDecimal latitude,
        BigDecimal longitude,
        Instant startedAt,
        Instant endedAt
        ) {}
