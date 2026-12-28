package com.database.service.impl;

import com.database.common.util.ApiResponse;
import com.database.common.util.ResponseUtil;
import com.database.common.util.UserTokenUtil;
import com.database.dto.user.AuthenticateUserRequest;
import com.database.dto.user.LogOutRequest;
import com.database.dto.user.UserAuthenticationResponse;
import com.database.entity.Customer;
import com.database.entity.UserToken;
import com.database.repository.CustomerRepository;
import com.database.repository.UserTokenRepository;
import com.database.security.JwtService;
import com.database.service.CustomerAuthenticationService;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CustomAuthenticationServiceImpl implements CustomerAuthenticationService {
    private final CustomerRepository customerRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserTokenRepository userTokenRepository;

    public CustomAuthenticationServiceImpl(CustomerRepository customerRepository, JwtService jwtService, AuthenticationManager authenticationManager, UserTokenRepository userTokenRepository) {
        this.customerRepository = customerRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userTokenRepository = userTokenRepository;
    }


    @Override
    @Transactional
    public ApiResponse<?> authenticate(AuthenticateUserRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(),
                                        request.getPassword()));
            Optional<Customer> customer = customerRepository.findByEmail(request.getEmail());
            Customer newCustomer = customer.get();
            String accessToken = jwtService.generateAccessToken(customer);
            String refreshToken = jwtService.generateRefreshToken(customer);
            UserToken userToken = UserTokenUtil.saveToken(newCustomer,accessToken,userTokenRepository, refreshToken);
            UserAuthenticationResponse response = new UserAuthenticationResponse();
            response.setAccessToken(userToken.getAccessToken());
            response.setRefreshToken(userToken.getRefreshToken());
            return ResponseUtil.getSuccessfulApiResponse(response,"Login successful.");
        } catch (BadCredentialsException e) {
            return ResponseUtil.getFailureResponse("Invalid username or password.");
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> logout(LogOutRequest logOutRequest) {
        String token = logOutRequest.getRefreshToken();
        UserToken storedToken = userTokenRepository.findByRefreshTokenAndLoggedOutFalse(token);
        if (storedToken != null) {
            storedToken.setLoggedOut(true);
            userTokenRepository.save(storedToken);
            SecurityContextHolder.clearContext();
            return ResponseUtil.getSuccessResponse("Logout successful.");
        }
        return ResponseUtil.getFailureResponse("Invalid token.");
    }
}
