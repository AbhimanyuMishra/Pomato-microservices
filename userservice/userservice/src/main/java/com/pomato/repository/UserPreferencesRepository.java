package com.pomato.userservice.repository;
import com.pomato.userservice.entity.UserPreferences;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserPreferencesRepository extends JpaRepository<UserPreferences, UUID> {}
