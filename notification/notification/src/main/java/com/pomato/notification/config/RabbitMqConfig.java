
package com.pomato.notification.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RabbitMqConfig {
    @Bean
    public MessageConverter messageConverter() {

        return new JacksonJsonMessageConverter();
    }

    public static final String EXCHANGE =
            "pomato.notification.exchange";

    public static final String OTP_QUEUE =
            "pomato.otp.request.queue";

    public static final String OTP_ROUTING_KEY =
            "otp.request";

    @Bean
    public TopicExchange notificationExchange() {

        return new TopicExchange(EXCHANGE, true, false);
    }

    @Bean
    public Queue otpRequestQueue() {

        return new Queue(OTP_QUEUE, true);
    }

    @Bean
    public Binding otpRequestBinding(
            Queue otpRequestQueue,
            TopicExchange notificationExchange
    ) {

        return BindingBuilder
                .bind(otpRequestQueue)
                .to(notificationExchange)
                .with(OTP_ROUTING_KEY);
    }
}
