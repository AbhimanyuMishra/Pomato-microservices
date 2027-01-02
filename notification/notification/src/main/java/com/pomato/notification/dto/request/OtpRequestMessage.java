
package com.pomato.notification.dto.request;

import com.pomato.notification.enums.OtpPurpose;

import java.util.UUID;

public record OtpRequestMessage(

        UUID eventId,

        UUID userId,

        String email,

        String phoneNumber,

        OtpPurpose purpose

) {
}
