package com.pomato.addressservice.entity;

import com.pomato.addressservice.enums.AddressUsageType;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "address_usage_history")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressUsageHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "history_id")
    private UUID historyId;

    @Column(name = "address_id")
    private UUID addressId;

    @Column(name = "user_id")
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "usage_type", length = 30)
    private AddressUsageType usageType;

    @Column(name = "used_at")
    private Instant usedAt;

}
