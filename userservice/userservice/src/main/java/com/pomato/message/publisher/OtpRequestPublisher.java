package com.pomato.message.publisher;

import com.pomato.config.RabbitMqConfig;
import com.pomato.dto.request.OtpRequestMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OtpRequestPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publish(OtpRequestMessage message) {

        rabbitTemplate.convertAndSend(
                RabbitMqConfig.NOTIFICATION_EXCHANGE,
                RabbitMqConfig.OTP_ROUTING_KEY,
                message
        );

        log.info(
                "OTP request published successfully. Event ID: {}",
                message.eventId()
        );
    }
}