package com.pomato.shared.repository;
import com.pomato.shared.entity.DeadLetterEvents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DeadLetterEventsRepository extends JpaRepository<DeadLetterEvents, UUID> {}
