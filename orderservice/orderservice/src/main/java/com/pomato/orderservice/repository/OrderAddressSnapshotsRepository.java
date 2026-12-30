package com.pomato.orderservice.repository;

import java.util.UUID;
import com.pomato.orderservice.entity.OrderAddressSnapshots;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderAddressSnapshotsRepository extends JpaRepository<OrderAddressSnapshots, UUID> {}
