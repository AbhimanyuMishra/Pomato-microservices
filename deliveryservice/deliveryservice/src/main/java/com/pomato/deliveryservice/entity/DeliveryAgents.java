package com.pomato.deliveryservice.entity;

import com.pomato.deliveryservice.enums.AgentAvailabilityStatus;
import com.pomato.deliveryservice.enums.AgentOnboardingStatus;
import com.pomato.deliveryservice.enums.AgentVerificationStatus;
import com.pomato.deliveryservice.enums.VehicleType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.*;

@Entity
@Table(name = "delivery_agents")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAgents {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "agent_id")
    private UUID agentId;

    @Column(name = "user_id")
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", length = 30)
    private VehicleType vehicleType;

    @Column(name = "vehicle_registration_number", length = 30)
    private String vehicleRegistrationNumber;

    @Column(name = "driving_license_number", length = 100)
    private String drivingLicenseNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", length = 30)
    private AgentVerificationStatus verificationStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "availability_status", length = 30)
    private AgentAvailabilityStatus availabilityStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "onboarding_status", length = 30)
    private AgentOnboardingStatus onboardingStatus;

    @Column(name = "rating", precision = 3, scale = 2)
    private BigDecimal rating;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

}
