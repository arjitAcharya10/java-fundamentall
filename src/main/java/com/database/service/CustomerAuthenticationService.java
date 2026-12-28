package com.database.service;

import com.database.common.util.ApiResponse;
import com.database.dto.user.AuthenticateUserRequest;
import com.database.dto.user.LogOutRequest;

public interface CustomerAuthenticationService {
    ApiResponse<?> authenticate(AuthenticateUserRequest authenticateUserRequest);
    ApiResponse<?> logout(LogOutRequest logOutRequest);
}
