package com.pomato.catalog.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "item_addons")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemAddons {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "addon_id")
    private UUID addonId;

    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "addon_name", length = 100)
    private String addonName;

    @Column(name = "description")
    private String description;

    @Column(name = "additional_price", precision = 12, scale = 2)
    private BigDecimal additionalPrice;

    @Column(name = "is_available")
    private Boolean isAvailable;

    @Column(name = "created_at")
    private Instant createdAt;

}