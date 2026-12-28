package com.database.report;

import com.database.common.service.impl.MailServiceImpl;
import com.database.dto.PaymentReportDTO;
import com.database.dto.SendEmailRequest.SendEmailRequest;
import com.database.dto.SendEmailRequest.SendEmailRequestJasper;
import com.database.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
        private final PaymentRepository paymentRepository;
        private final MailServiceImpl mailService;

        public byte[] generatePaymentReport(Integer paymentId) throws Exception {
            PaymentReportDTO payment = paymentRepository.findPaymentReport(paymentId)
                    .orElseThrow(() -> new RuntimeException("Payment not found"));
            try (InputStream reportStream = getClass().getResourceAsStream(
                            "/report/payment-receipt.jrxml")) {
                if (reportStream == null) {
                    throw new FileNotFoundException("Jasper report template not found");
                }
                JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
                JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(payment));
                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);
                return JasperExportManager.exportReportToPdf(jasperPrint);
            }
        }

        // Generate PDF and send through email
        public void generateAndSendPaymentReport(Integer paymentId, String recipientEmail) throws Exception {
            byte[] pdf = generatePaymentReport(paymentId);
            SendEmailRequestJasper request = new SendEmailRequestJasper();
            request.setRecipient(recipientEmail);
            request.setSubject("Your Wallet Account Report");
            request.setMessage("<h3>Dear Customer,</h3>" + "<p>Please find your wallet account report attached.</p>");
            mailService.sendEmail(request, pdf);
        }
}

