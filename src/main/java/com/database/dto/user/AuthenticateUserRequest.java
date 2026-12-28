package com.database.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthenticateUserRequest {
    private String email;
    private String password;
}
