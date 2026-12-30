package com.pomato.deliveryservice.repository;

import java.util.UUID;
import com.pomato.deliveryservice.entity.DeliveryAgentDocuments;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryAgentDocumentsRepository extends JpaRepository<DeliveryAgentDocuments, UUID> {}
