package com.database.controller;

import com.database.common.util.ApiResponse;
import com.database.service.CustomerTestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/customer/test")
public class CustomerTestController {

    private final CustomerTestService customerTestService;

    public CustomerTestController(CustomerTestService customerTestService) {
        this.customerTestService = customerTestService;
    }

    @GetMapping("/register-from-test")
    public ResponseEntity<ApiResponse<?>> registerFromTest() {
     return ResponseEntity.ok(customerTestService.registerCustomersFromTest());
    }
}
