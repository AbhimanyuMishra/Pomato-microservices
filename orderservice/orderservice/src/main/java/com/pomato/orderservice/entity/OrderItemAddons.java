package com.pomato.orderservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "order_item_addons")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemAddons {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "order_item_addon_id")
    private UUID orderItemAddonId;

    @Column(name = "order_item_id")
    private UUID orderItemId;

    @Column(name = "addon_id")
    private UUID addonId;

    @Column(name = "addon_name_snapshot", length = 150)
    private String addonNameSnapshot;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "unit_price", precision = 12, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_price", precision = 12, scale = 2)
    private BigDecimal totalPrice;

}
