package com.database.repository;

import com.database.enums.EmailStatus;
import com.database.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface EmailLogRepository extends JpaRepository<EmailLog,Integer> {
    Optional<EmailLog> findWithCustomerById(Integer id);
    List<EmailLog> findTop50ByStatusAndNextRetryAtLessThanEqual(EmailStatus emailStatus, Instant now);
}
