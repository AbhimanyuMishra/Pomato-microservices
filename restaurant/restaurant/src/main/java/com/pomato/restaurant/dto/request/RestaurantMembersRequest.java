package com.pomato.restaurant.dto.request;
        import com.pomato.restaurant.enums.MembershipStatus;
import com.pomato.restaurant.enums.RestaurantMembershipRole;
import java.time.Instant;
import java.util.UUID;
        public record RestaurantMembersRequest(
            UUID restaurantId,
        UUID userId,
        RestaurantMembershipRole membershipRole,
        MembershipStatus membershipStatus,
        UUID invitedBy,
        Instant joinedAt
        ) {}
