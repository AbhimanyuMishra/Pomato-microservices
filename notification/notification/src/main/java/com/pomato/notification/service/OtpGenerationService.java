package com.pomato.notification.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class OtpGenerationService {

    private final SecureRandom secureRandom = new SecureRandom();

    public String generateOtp() {

        int otp = secureRandom.nextInt(900_000) + 100_000;

        return String.valueOf(otp);
    }
}