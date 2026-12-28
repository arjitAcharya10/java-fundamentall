package com.database.esewa.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class EsewaCallBackResponse {

    private String transactionUuid;
    private String status;
    private String message;
}
