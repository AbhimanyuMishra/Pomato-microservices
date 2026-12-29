package com.pomato.userservice.repository;
import com.pomato.userservice.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsersRepository extends JpaRepository<Users, UUID> {}
