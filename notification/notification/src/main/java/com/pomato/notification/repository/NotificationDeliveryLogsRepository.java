package com.pomato.notification.repository;

import java.util.UUID;
import com.pomato.notification.entity.NotificationDeliveryLogs;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationDeliveryLogsRepository extends JpaRepository<NotificationDeliveryLogs, UUID> {}
