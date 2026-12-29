package com.pomato.addressservice.repository;
import com.pomato.addressservice.entity.AddressUsageHistory;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AddressUsageHistoryRepository extends JpaRepository<AddressUsageHistory, UUID> {}
