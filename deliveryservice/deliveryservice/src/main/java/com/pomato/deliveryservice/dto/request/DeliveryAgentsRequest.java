package com.pomato.deliveryservice.dto.request;
        import com.pomato.deliveryservice.enums.AgentAvailabilityStatus;
import com.pomato.deliveryservice.enums.AgentOnboardingStatus;
import com.pomato.deliveryservice.enums.AgentVerificationStatus;
import com.pomato.deliveryservice.enums.VehicleType;
import java.math.BigDecimal;
import java.util.UUID;
        public record DeliveryAgentsRequest(
            UUID userId,
        VehicleType vehicleType,
        String vehicleRegistrationNumber,
        String drivingLicenseNumber,
        AgentVerificationStatus verificationStatus,
        AgentAvailabilityStatus availabilityStatus,
        AgentOnboardingStatus onboardingStatus,
        BigDecimal rating
        ) {}
