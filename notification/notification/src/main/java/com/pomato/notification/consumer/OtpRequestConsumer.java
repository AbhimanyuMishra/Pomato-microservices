
package com.pomato.notification.consumer;

import com.pomato.notification.config.RabbitMqConfig;
import com.pomato.notification.dto.request.OtpRequestMessage;
import com.pomato.notification.enums.OtpChannel;
import com.pomato.notification.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OtpRequestConsumer {

    private final OtpService otpService;

    @RabbitListener(queues = RabbitMqConfig.OTP_QUEUE)
    public void consumeOtpRequest(OtpRequestMessage message) {

        if (message == null || message.eventId() == null) {
            throw new IllegalArgumentException(
                    "Invalid OTP request message"
            );
        }

        System.out.println("\n================================");
        System.out.println("     POMATO OTP NOTIFICATION");
        System.out.println("================================");

        System.out.println("Event ID: " + message.eventId());
        System.out.println("User ID: " + message.userId());

        if (message.email() != null &&
                !message.email().isBlank()) {

            String emailOtp = otpService.generateAndStoreOtp(
                    message.email(),
                    OtpChannel.EMAIL,
                    message.purpose()
            );

            System.out.println("EMAIL: " + message.email());
            System.out.println("EMAIL OTP: " + emailOtp);
        }

        if (message.phoneNumber() != null &&
                !message.phoneNumber().isBlank()) {

            String phoneOtp = otpService.generateAndStoreOtp(
                    message.phoneNumber(),
                    OtpChannel.PHONE,
                    message.purpose()
            );

            System.out.println("PHONE: " + message.phoneNumber());
            System.out.println("PHONE OTP: " + phoneOtp);
        }

        System.out.println("EXPIRY: 5 MINUTES");
        System.out.println("================================\n");
    }
}
