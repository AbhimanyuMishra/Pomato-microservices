package com.pomato.notification.repository;

import java.util.UUID;
import com.pomato.notification.entity.NotificationTemplates;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationTemplatesRepository extends JpaRepository<NotificationTemplates, UUID> {}
