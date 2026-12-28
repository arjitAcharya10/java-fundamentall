package com.database.esewa.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class InitiatePaymentRequest {
    private String customerUniqueId;
    private BigDecimal amount;
}
