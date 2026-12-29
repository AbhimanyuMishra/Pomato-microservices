package com.pomato.catalog.dto.request;
        import com.pomato.catalog.enums.FoodType;
import com.pomato.catalog.enums.ItemStatus;
import com.pomato.catalog.enums.SpiceLevel;
import java.math.BigDecimal;
import java.util.UUID;
        public record MenuItemsRequest(
            UUID categoryId,
        String itemName,
        String description,
        String itemImageUrl,
        BigDecimal basePrice,
        String currency,
        FoodType foodType,
        SpiceLevel spiceLevel,
        Integer preparationTimeMinutes,
        ItemStatus itemStatus
        ) {}
