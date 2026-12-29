package com.database.controller;

import com.database.common.util.ApiResponse;
import com.database.dto.user.CreatePaymentRequest;
import com.database.dto.payment.DeductedPaymentRequest;
import com.database.service.PaymentHelperService;
import com.database.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController {

    private final PaymentHelperService paymentServiceHelper;

    public PaymentController(PaymentHelperService paymentServiceHelper) {
        this.paymentServiceHelper = paymentServiceHelper;
    }

    @PostMapping("/create")
    public ResponseEntity<ApiResponse<?>> createPayment(@Valid @RequestBody CreatePaymentRequest request) {
        PaymentService service = paymentServiceHelper.getPaymentService(request.getTransferType(), request.getBalance());
        return ResponseEntity.ok(service.createPayment(request));
    }

    @PostMapping("/deduct")
    public ResponseEntity<ApiResponse<?>> deductPayment(@Valid @RequestBody DeductedPaymentRequest request) {
        PaymentService service = paymentServiceHelper.getPaymentService(request.getTransferType(), request.getBalance());
        return ResponseEntity.ok(service.deductPayment(request));
    }
}
