package com.pomato.addressservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(
        name = "addresses",
        indexes = { @Index(name = "idx_address_user_id", columnList = "user_id") }
)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId;

    // Internal User Service UUID
    @Column(name = "user_id", nullable = false, updatable = false)
    private UUID userId;

    @Builder.Default
    @Column(name = "label", length = 40)
    private String label = "Home";

    @Column(name = "contact_name", length = 100)
    private String contactName;

    @Column(name = "landmark", length = 150)
    private String landmark;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "street")
    private String street;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Builder.Default
    @Column(name = "country")
    private String country = "India";

    @Column(name = "zipcode", length = 10)
    private String zipcode;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "address_type")
    private AddressType addressType = AddressType.HOME;

    @Column(precision = 9, scale = 6)
    private BigDecimal latitude;

    @Column(precision = 9, scale = 6)
    private BigDecimal longitude;

    @Builder.Default
    @Column(name = "is_default")
    private boolean isDefault = false;
}