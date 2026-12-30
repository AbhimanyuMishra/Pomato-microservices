package com.pomato.shared.repository;

import java.util.UUID;
import com.pomato.shared.entity.InboxEvents;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InboxEventsRepository extends JpaRepository<InboxEvents, UUID> {}
