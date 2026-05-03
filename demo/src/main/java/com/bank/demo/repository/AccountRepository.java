package com.bank.demo.repository;

import com.bank.demo.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    // No additional methods needed - JpaRepository provides all basic CRUD operations
}