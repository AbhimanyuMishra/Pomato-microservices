package com.pomato.catalog.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "item_price_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemPriceHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "price_history_id")
    private UUID priceHistoryId;

    @Column(name = "item_id")
    private UUID itemId;

    @Column(name = "branch_id")
    private UUID branchId;

    @Column(name = "old_price", precision = 12, scale = 2)
    private BigDecimal oldPrice;

    @Column(name = "new_price", precision = 12, scale = 2)
    private BigDecimal newPrice;

    @Column(name = "currency", length = 3)
    private String currency;

    @Column(name = "changed_by")
    private UUID changedBy;

    @Column(name = "effective_at")
    private Instant effectiveAt;

}