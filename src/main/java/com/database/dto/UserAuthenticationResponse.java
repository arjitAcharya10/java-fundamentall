package com.database.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserAuthenticationResponse {
    private String accessToken;
    private String refreshToken;
}
