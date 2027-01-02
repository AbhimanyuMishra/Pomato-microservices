package com.pomato.config;

public final class RabbitMqConfig {

    public static final String NOTIFICATION_EXCHANGE =
            "pomato.notification.exchange";

    public static final String OTP_ROUTING_KEY =
            "otp.request";

    private RabbitMqConfig() {
    }
}