package com.database.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogOutRequest {
    private String refreshToken;
}
