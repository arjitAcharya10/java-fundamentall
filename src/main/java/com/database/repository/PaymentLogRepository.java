package com.database.repository;

import com.database.entity.PaymentLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentLogRepository extends JpaRepository<PaymentLog, Integer> {
    Optional<PaymentLog> findByTransactionUuid(String transactionUuid);
}
