package com.pomato.shared.repository;
import com.pomato.shared.entity.OutboxEvents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OutboxEventsRepository extends JpaRepository<OutboxEvents, UUID> {}
