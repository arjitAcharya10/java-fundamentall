package com.database.service;

import com.database.common.ApiResponse;
import com.database.dto.CreateCustomerRequest;

public interface CustomerService {
    ApiResponse<?> createCustomer(CreateCustomerRequest request);
}
