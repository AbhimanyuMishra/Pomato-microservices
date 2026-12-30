package com.pomato.repository;

import java.util.UUID;
import com.pomato.entity.UserPreferences;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserPreferencesRepository extends JpaRepository<UserPreferences, UUID> {}
