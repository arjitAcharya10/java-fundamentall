package com.database.service;

import com.database.dto.CreatePaymentRequest;
import com.database.dto.DeductedPaymentRequest;
import com.database.entity.Payment;

public interface PaymentService {
     Payment createPayment(CreatePaymentRequest request);
     Payment deductPayment(DeductedPaymentRequest request);
}
