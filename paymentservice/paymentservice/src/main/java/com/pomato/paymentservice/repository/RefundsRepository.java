package com.pomato.paymentservice.repository;

import java.util.UUID;
import com.pomato.paymentservice.entity.Refunds;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RefundsRepository extends JpaRepository<Refunds, UUID> {}
