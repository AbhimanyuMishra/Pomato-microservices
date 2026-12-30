package com.pomato.orderservice.dto.response;
        import com.pomato.orderservice.enums.OrderChargeType;
import java.math.BigDecimal;
import java.util.UUID;
        public record OrderPriceBreakdownResponse(
            UUID breakdownId,
        UUID orderId,
        OrderChargeType chargeType,
        String description,
        BigDecimal amount,
        String currency
        ) {}
