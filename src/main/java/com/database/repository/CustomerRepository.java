package com.database.repository;

import com.database.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository  extends JpaRepository<Customer,Integer> {
    Optional<Customer> findByUniqueId(String uniqueId);
    Optional<Customer> findByEmail(String email);
}
