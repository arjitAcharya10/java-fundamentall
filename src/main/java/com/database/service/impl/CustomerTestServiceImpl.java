package com.database.service.impl;

import com.database.common.util.ApiResponse;
import com.database.common.util.ResponseUtil;
import com.database.dto.user.CreateCustomerRequest;
import com.database.entity.CustomerTest;
import com.database.repository.CustomerTestRepository;
import com.database.service.CustomerService;
import com.database.service.CustomerTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerTestServiceImpl implements CustomerTestService {
    private final CustomerTestRepository customerTestRepository;
    private final CustomerService customerService;

    public ApiResponse<?> registerCustomersFromTest() {
        List<CustomerTest> customers = customerTestRepository.findAll();
        for (CustomerTest testCustomer : customers) {
            CreateCustomerRequest request = new CreateCustomerRequest();
            request.setName(testCustomer.getName());
            request.setEmail(testCustomer.getEmail());
            request.setPhone(testCustomer.getPhone());
            request.setAddress(testCustomer.getAddress());
            request.setGender(testCustomer.getGender());
            request.setDateOfBirth(testCustomer.getDateOfBirth());
            request.setPassword(testCustomer.getPassword());
            customerService.createCustomer(request);
        }
        return ResponseUtil.getSuccessResponse("Customer Created Successfully");
    }
}
