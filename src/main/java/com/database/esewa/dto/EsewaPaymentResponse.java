package com.database.esewa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EsewaPaymentResponse {
    private String paymentUrl;
    private Map<String, String> fields;
}
