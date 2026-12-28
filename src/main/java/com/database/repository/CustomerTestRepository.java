package com.database.repository;

import com.database.entity.CustomerTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerTestRepository extends JpaRepository<CustomerTest, Integer> {
}
