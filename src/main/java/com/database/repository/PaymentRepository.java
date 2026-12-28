package com.database.repository;

import com.database.dto.PaymentReportDTO;
import com.database.entity.Payment;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Integer> {
    Payment findByCustomerUniqueId(String customerId);
    @Query("""
        SELECT new com.database.dto.PaymentReportDTO(
            p.id,
            c.name,
            c.uniqueId,
            p.balance
        )
        FROM Payment p
        JOIN p.customer c
        WHERE p.id = :paymentId
    """)
    Optional<PaymentReportDTO> findPaymentReport(
            @Param("paymentId") Integer paymentId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
             SELECT p FROM Payment p
             WHERE p.id = :paymentId
        """)
    Optional<Payment> findByIdForUpdate(@Param("paymentId") Integer paymentId);
}
