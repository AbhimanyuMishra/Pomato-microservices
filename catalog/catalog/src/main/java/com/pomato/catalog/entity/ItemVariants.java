package com.pomato.catalog.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "item_variants")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemVariants {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "variant_id")
    private UUID variantId;

    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "variant_name", length = 100)
    private String variantName;

    @Column(name = "additional_price", precision = 12, scale = 2)
    private BigDecimal additionalPrice;

    @Column(name = "is_available")
    private Boolean isAvailable;

    @Column(name = "created_at")
    private Instant createdAt;

}