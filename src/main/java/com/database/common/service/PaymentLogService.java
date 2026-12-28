package com.database.common.service;

import com.database.entity.Payment;
import com.database.enums.PaymentStatus;

import java.math.BigDecimal;

public interface PaymentLogService {
    void createPaymentLog(Payment payment, BigDecimal amount, String paymentMethod, String paymentCase, PaymentStatus status);
}
