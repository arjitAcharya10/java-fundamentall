package com.database.repository;

import com.database.enums.EmailStatus;
import com.database.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface EmailLogRepository extends JpaRepository<EmailLog,Integer> {
    @Query("""
        SELECT e
        FROM EmailLog e
        JOIN FETCH e.customer
        WHERE e.id = :id
    """)
    Optional<EmailLog> findByIdWithCustomer(@Param("id") Integer id);
    List<EmailLog> findTop50ByStatusAndNextRetryAtLessThanEqual(EmailStatus emailStatus, Instant now);
}
