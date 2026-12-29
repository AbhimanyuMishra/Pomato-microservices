package com.pomato.deliveryservice.dto.request;
        import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
        public record DeliveryLocationsRequest(
            UUID agentId,
        UUID orderId,
        BigDecimal latitude,
        BigDecimal longitude,
        BigDecimal accuracyMeters,
        BigDecimal speed,
        BigDecimal heading,
        Instant recordedAt
        ) {}
