package com.database.common.util;

import com.database.entity.Customer;
import com.database.entity.UserToken;
import com.database.repository.UserTokenRepository;


public class UserTokenUtil {
    public static UserToken saveToken(Customer customer, String accessToken, UserTokenRepository tokenRepo, String refreshToken) {
        UserToken token = new UserToken();
        token.setCustomer(customer);
        token.setAccessToken(accessToken);
        token.setRefreshToken(refreshToken);
        token.setLoggedOut(false);
        return tokenRepo.save(token);
    }
}
