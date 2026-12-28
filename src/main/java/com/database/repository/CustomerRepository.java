package com.database.repository;

import com.database.entity.Customer;
import com.database.report.dto.CustomerReportDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository  extends JpaRepository<Customer,Integer> {
    Optional<Customer> findByUniqueId(String uniqueId);
    Optional<Customer> findByEmail(String email);
    @Query("""
        SELECT new com.database.report.dto.CustomerReportDTO(
            c.id,
            c.name,
            c.email,
            c.phone,
            c.address,
            c.gender,
            c.dateOfBirth
        )
        FROM Customer c
        WHERE c.id = :customerId
    """)
    Optional<CustomerReportDTO> findCustomerReport(@Param("customerId") Integer customerId);
}
