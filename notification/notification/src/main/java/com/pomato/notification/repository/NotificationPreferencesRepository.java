package com.pomato.notification.repository;

import java.util.UUID;
import com.pomato.notification.entity.NotificationPreferences;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationPreferencesRepository extends JpaRepository<NotificationPreferences, UUID> {}
