package com.pomato.addressservice.repository;
import com.pomato.addressservice.entity.UserAddresses;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserAddressesRepository extends JpaRepository<UserAddresses, UUID> {}
