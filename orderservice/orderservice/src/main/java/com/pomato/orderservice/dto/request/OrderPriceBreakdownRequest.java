package com.pomato.orderservice.dto.request;
        import com.pomato.orderservice.enums.OrderChargeType;
import java.math.BigDecimal;
import java.util.UUID;
        public record OrderPriceBreakdownRequest(
            UUID orderId,
        OrderChargeType chargeType,
        String description,
        BigDecimal amount,
        String currency
        ) {}
