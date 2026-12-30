package com.pomato.identity.repository;

import java.util.UUID;
import com.pomato.identity.entity.LoginHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LoginHistoryRepository extends JpaRepository<LoginHistory, UUID> {}
