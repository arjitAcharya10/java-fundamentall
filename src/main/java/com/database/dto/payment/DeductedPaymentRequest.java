package com.database.dto.payment;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class DeductedPaymentRequest {
    @NotBlank(message = "UniqueId id required")
    private String uniqueId;
    @NotBlank(message = "Transfer type is required")
    private String transferType;
    private BigDecimal balance;
}
