package com.pomato.shared.repository;

import java.util.UUID;
import com.pomato.shared.entity.OutboxEvents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OutboxEventsRepository extends JpaRepository<OutboxEvents, UUID> {}
