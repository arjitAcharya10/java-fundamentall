package com.database.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class CreatePaymentRequest {
    @NotBlank(message = "Unique ID is required")
    private String uniqueId;
    private String transferType;
    private BigDecimal balance;
}
