package com.pomato.addressservice.dto.request;
        import com.pomato.address.enums.AddressUsageType;
import java.time.Instant;
import java.util.UUID;
        public record AddressUsageHistoryRequest(
            UUID addressId,
        UUID userId,
        AddressUsageType usageType,
        Instant usedAt
        ) {}
