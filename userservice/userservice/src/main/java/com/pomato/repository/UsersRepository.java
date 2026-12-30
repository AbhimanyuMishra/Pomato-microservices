package com.pomato.repository;

import java.util.UUID;
import com.pomato.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsersRepository extends JpaRepository<Users, UUID> {}
