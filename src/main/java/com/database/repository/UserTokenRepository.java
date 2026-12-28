package com.database.repository;

import com.database.entity.UserToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTokenRepository extends JpaRepository<UserToken, Integer> {
    UserToken findByRefreshTokenAndLoggedOutFalse(String token);
}
