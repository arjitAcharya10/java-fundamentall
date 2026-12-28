package com.database.esewa.controller;


import com.database.esewa.dto.InitiatePaymentRequest;
import com.database.esewa.service.EsewaService;
import com.database.esewa.dto.EsewaCallBackResponse;
import com.database.esewa.dto.EsewaPaymentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payment/esewa")
@RequiredArgsConstructor
public class EsewaController {

    private final EsewaService esewaService;

    @PostMapping("/initiate")
    public ResponseEntity<EsewaPaymentResponse> initiatePayment(@RequestBody InitiatePaymentRequest request) {
        return ResponseEntity.ok(esewaService.initiatePayment(request));
    }

    @GetMapping("/success")
    public ResponseEntity<EsewaCallBackResponse> success(@RequestParam String data) {
        return ResponseEntity.ok(esewaService.handleSuccess(data));
    }

    @GetMapping("/failure")
    public ResponseEntity<EsewaCallBackResponse> failure(@RequestParam(required = false) String data) {
        if (data == null || data.isBlank()) {
            return ResponseEntity.ok(new EsewaCallBackResponse(null, "PENDING", "Payment could not be confirmed. Check transaction status."));
        }
        return ResponseEntity.ok(esewaService.handleFailure(data));
    }
}
