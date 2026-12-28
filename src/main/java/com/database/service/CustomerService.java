package com.database.service;

import com.database.common.util.ApiResponse;
import com.database.dto.user.CreateCustomerRequest;

public interface CustomerService {
    ApiResponse<?> createCustomer(CreateCustomerRequest request);
}
