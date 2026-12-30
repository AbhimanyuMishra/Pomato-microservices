package com.pomato.repository;

import com.pomato.entity.UserRoleGrants;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRoleGrantsRepository extends JpaRepository<UserRoleGrants, UUID> {

}
