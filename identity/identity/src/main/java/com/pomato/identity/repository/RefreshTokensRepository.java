package com.pomato.identity.repository;

import java.util.UUID;
import com.pomato.identity.entity.RefreshTokens;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RefreshTokensRepository extends JpaRepository<RefreshTokens, UUID> {}
