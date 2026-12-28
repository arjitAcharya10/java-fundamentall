package com.database.common.service.impl;

import com.database.common.service.PaymentLogService;
import com.database.entity.Payment;
import com.database.entity.PaymentLog;
import com.database.enums.PaymentStatus;
import com.database.repository.PaymentLogRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentLogServiceImpl implements PaymentLogService {
    private final PaymentLogRepository paymentLogRepository;

    public PaymentLogServiceImpl(PaymentLogRepository paymentLogRepository) {
        this.paymentLogRepository = paymentLogRepository;
    }


    @Override
    public void createPaymentLog(Payment payment, BigDecimal amount, String paymentMethod, String paymentCase, PaymentStatus status) {
        PaymentLog log = new PaymentLog();
        log.setPayment(payment);
        log.setAmount(amount);
        log.setPaymentMethod(paymentMethod);
        log.setPaymentCase(paymentCase);
        log.setTransactionUuid(UUID.randomUUID().toString());
        log.setStatus(status);
        log.setCreatedAt(LocalDateTime.now());
        paymentLogRepository.save(log);
    }
}
