package com.pomato.paymentservice.repository;
import com.pomato.paymentservice.entity.PaymentWebhookEvents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentWebhookEventsRepository extends JpaRepository<PaymentWebhookEvents, UUID> {}
