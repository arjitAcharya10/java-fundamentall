package com.database.dto.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentReportDTO {
    private Integer paymentId;
    private String customerName;
    private String customerUniqueId;
    private BigDecimal balance;
}
