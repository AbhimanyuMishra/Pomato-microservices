package com.pomato.catalog.entity;

import com.pomato.catalog.enums.FoodType;
import com.pomato.catalog.enums.ItemStatus;
import com.pomato.catalog.enums.SpiceLevel;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "menu_items")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItems {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "category_id")
    private UUID categoryId;

    @Column(name = "item_name", length = 200)
    private String itemName;

    @Column(name = "description")
    private String description;

    @Column(name = "item_image_url")
    private String itemImageUrl;

    @Column(name = "base_price", precision = 12, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "currency", length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(name = "food_type", length = 30)
    private FoodType foodType;

    @Enumerated(EnumType.STRING)
    @Column(name = "spice_level", length = 30)
    private SpiceLevel spiceLevel;

    @Column(name = "preparation_time_minutes")
    private Integer preparationTimeMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_status", length = 30)
    private ItemStatus itemStatus;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Version
    @Column(name = "version")
    private Long version;

}
