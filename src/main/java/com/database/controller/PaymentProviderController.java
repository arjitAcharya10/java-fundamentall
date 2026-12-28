package com.database.controller;

import com.database.common.ApiResponse;
import com.database.common.ResponseUtil;
import com.database.dto.UpdatePaymentProviderRequest;
import com.database.entity.PaymentProvider;
import com.database.service.PaymentProviderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payment/provider")
public class PaymentProviderController {
    private final PaymentProviderService paymentProviderService;

    public PaymentProviderController(PaymentProviderService paymentProviderService) {
        this.paymentProviderService = paymentProviderService;
    }

    @PostMapping("create")
    public ApiResponse<?> updatePaymentProvider(@RequestBody UpdatePaymentProviderRequest paymentProvider) {
        return paymentProviderService.updatePaymentProvider(paymentProvider);
    }
}
