package com.pomato.repository;
import com.pomato.entity.UserRoles;
import com.pomato.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRolesRepository extends JpaRepository<UserRoles, UserRoleId> {}
