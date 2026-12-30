package com.pomato.addressservice.dto.response;
        import com.pomato.addressservice.enums.AddressUsageType;
import java.time.Instant;
import java.util.UUID;
        public record AddressUsageHistoryResponse(
            UUID historyId,
        UUID addressId,
        UUID userId,
        AddressUsageType usageType,
        Instant usedAt
        ) {}
