package com.database.service;

import com.database.common.util.ApiResponse;
import com.database.dto.payment.UpdatePaymentProviderRequest;

public interface PaymentProviderService {
    ApiResponse<?> updatePaymentProvider(UpdatePaymentProviderRequest request);
}
