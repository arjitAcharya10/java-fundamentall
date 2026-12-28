package com.database.service;

import com.database.common.ApiResponse;
import com.database.dto.AuthenticateUserRequest;
import com.database.dto.LogOutRequest;

public interface CustomerAuthenticationService {
    ApiResponse<?> authenticate(AuthenticateUserRequest authenticateUserRequest);
    ApiResponse<?> logout(LogOutRequest logOutRequest);
}
