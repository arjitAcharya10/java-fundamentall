package com.database.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogOutRequest {
    private String refreshToken;
}
