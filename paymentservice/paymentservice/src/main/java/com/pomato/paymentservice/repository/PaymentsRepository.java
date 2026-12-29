package com.pomato.paymentservice.repository;
import com.pomato.paymentservice.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentsRepository extends JpaRepository<Payments, UUID> {}
