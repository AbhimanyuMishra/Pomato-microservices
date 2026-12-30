package com.pomato.paymentservice.repository;

import java.util.UUID;
import com.pomato.paymentservice.entity.PaymentAttempts;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentAttemptsRepository extends JpaRepository<PaymentAttempts, UUID> {}
