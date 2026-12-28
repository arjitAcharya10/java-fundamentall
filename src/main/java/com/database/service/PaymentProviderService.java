package com.database.service;

import com.database.common.ApiResponse;
import com.database.dto.UpdatePaymentProviderRequest;

public interface PaymentProviderService {
    ApiResponse<?> updatePaymentProvider(UpdatePaymentProviderRequest request);
}
