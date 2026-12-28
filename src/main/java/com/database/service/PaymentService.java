package com.database.service;

import com.database.common.util.ApiResponse;
import com.database.dto.user.CreatePaymentRequest;
import com.database.dto.payment.DeductedPaymentRequest;
import com.database.entity.Payment;

public interface PaymentService {
     ApiResponse<?> createPayment(CreatePaymentRequest request);
     ApiResponse<?> deductPayment(DeductedPaymentRequest request);
}
