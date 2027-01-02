package com.pomato.dto.request;

import com.pomato.enums.OtpPurpose;

import java.util.UUID;

public record OtpRequestMessage(
        UUID eventId,
        UUID userId,
        String email,
        String phoneNumber,
        OtpPurpose purpose
) {
}
