package com.pomato.userservice.repository;
import com.pomato.userservice.entity.UserStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserStatusHistoryRepository extends JpaRepository<UserStatusHistory, UUID> {}
