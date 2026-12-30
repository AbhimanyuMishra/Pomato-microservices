package com.pomato.addressservice.dto.request;
        import com.pomato.addressservice.enums.AddressUsageType;
import java.time.Instant;
import java.util.UUID;
        public record AddressUsageHistoryRequest(
            UUID addressId,
        UUID userId,
        AddressUsageType usageType,
        Instant usedAt
        ) {}
