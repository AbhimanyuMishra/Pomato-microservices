package com.pomato.repository;
import com.pomato.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface UserRepository extends JpaRepository<Users, UUID> {
    Boolean existsByEmail(String email);
    Boolean existsByPhoneNo(String phoneNo);
    Optional<Users> findByEmail(String email);
}
