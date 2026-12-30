package com.pomato.identity.repository;

import java.util.UUID;
import com.pomato.identity.entity.UserSessions;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserSessionsRepository extends JpaRepository<UserSessions, UUID> {}
