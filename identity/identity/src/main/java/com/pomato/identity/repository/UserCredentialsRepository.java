package com.pomato.identity.repository;
import com.pomato.identity.entity.UserCredentials;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserCredentialsRepository extends JpaRepository<UserCredentials, UUID> {}
