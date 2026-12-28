package com.database.controller;

import com.database.common.ApiResponse;
import com.database.dto.CreateCustomerRequest;
import com.database.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/customer")
public class CustomerController {
    private final  CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("create")
    public ResponseEntity<ApiResponse<?>> createCustomer(@RequestBody CreateCustomerRequest customer){
        return ResponseEntity.ok(customerService.createCustomer(customer));
    }
}
