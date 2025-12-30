package com.eazybytes.accounts.repository;

import com.eazybytes.accounts.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    public Optional<CustomerEntity> findByMobileNumber(String phoneNumber);
}
