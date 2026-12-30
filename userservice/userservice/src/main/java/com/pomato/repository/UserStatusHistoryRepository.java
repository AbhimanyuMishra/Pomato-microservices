package com.pomato.repository;

import java.util.UUID;
import com.pomato.entity.UserStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserStatusHistoryRepository extends JpaRepository<UserStatusHistory, UUID> {}
