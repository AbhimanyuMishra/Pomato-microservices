package com.pomato.paymentservice.repository;

import java.util.UUID;
import com.pomato.paymentservice.entity.PaymentTransactions;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentTransactionsRepository extends JpaRepository<PaymentTransactions, UUID> {}
