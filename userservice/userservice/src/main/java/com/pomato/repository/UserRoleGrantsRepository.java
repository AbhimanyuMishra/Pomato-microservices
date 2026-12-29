package com.pomato.userservice.repository;
import com.pomato.userservice.entity.UserRoleGrants;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRoleGrantsRepository extends JpaRepository<UserRoleGrants, UUID> {}
