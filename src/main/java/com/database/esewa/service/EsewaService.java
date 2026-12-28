package com.database.esewa.service;

import com.database.esewa.dto.EsewaCallBackResponse;
import com.database.esewa.dto.EsewaPaymentResponse;
import com.database.esewa.dto.InitiatePaymentRequest;

import java.math.BigDecimal;

public interface EsewaService {
    EsewaPaymentResponse initiatePayment(InitiatePaymentRequest request);
    EsewaCallBackResponse handleSuccess(String data);
    EsewaCallBackResponse handleFailure(String data);
}
