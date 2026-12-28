package com.database.common.config;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NotificationRequest {
    private String token;
    private String title;
    private String body;
}
