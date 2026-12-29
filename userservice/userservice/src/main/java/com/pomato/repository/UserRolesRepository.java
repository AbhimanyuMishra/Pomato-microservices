package com.pomato.userservice.repository;
import com.pomato.userservice.entity.UserRoles;
import com.pomato.userservice.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRolesRepository extends JpaRepository<UserRoles, UserRoleId> {}
