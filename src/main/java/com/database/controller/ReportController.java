package com.database.controller;

import com.database.report.PaymentReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final PaymentReportService reportService;

    @PostMapping("/payment/{paymentId}/send-email")
    public ResponseEntity<String> sendPaymentReport(@PathVariable Integer paymentId, @RequestParam String email)
            throws Exception {
        reportService.generateAndSendPaymentReport(paymentId, email);
        return ResponseEntity.ok("Payment report sent successfully");
    }
}
