package com.pomato.cart.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "cart_item_addons")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItemAddons {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cart_item_addon_id")
    private UUID cartItemAddonId;

    @Column(name = "cart_item_id")
    private UUID cartItemId;

    @Column(name = "addon_id")
    private UUID addonId;

    @Column(name = "addon_name_snapshot", length = 150)
    private String addonNameSnapshot;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "price_snapshot", precision = 12, scale = 2)
    private BigDecimal priceSnapshot;

}