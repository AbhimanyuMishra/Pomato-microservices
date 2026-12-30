package com.pomato.notification.repository;

import java.util.UUID;
import com.pomato.notification.entity.Notifications;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationsRepository extends JpaRepository<Notifications, UUID> {}
