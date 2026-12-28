package com.database.service;

import java.math.BigDecimal;

public interface PaymentHelperService {
    PaymentService getPaymentService(String transferType, BigDecimal amount);
}
