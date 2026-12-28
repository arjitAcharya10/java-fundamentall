package com.database.controller;

import com.database.common.util.ApiResponse;
import com.database.dto.user.AuthenticateUserRequest;
import com.database.dto.user.LogOutRequest;
import com.database.service.CustomerAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/customer")
public class CustomerAuthenticationController {
    private final CustomerAuthenticationService customerAuthenticationService;

    public CustomerAuthenticationController(CustomerAuthenticationService customerAuthenticationService) {
        this.customerAuthenticationService = customerAuthenticationService;
    }

    @PostMapping("login")
    public ApiResponse<?> authenticate(@RequestBody @Valid AuthenticateUserRequest authenticateUserRequest) {
        return customerAuthenticationService.authenticate(authenticateUserRequest);
    }

    @PostMapping("logout")
    public ApiResponse<?> logOut(@RequestBody @Valid LogOutRequest request){
      return customerAuthenticationService.logout(request);
    }
}
