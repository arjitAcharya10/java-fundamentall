package com.database.report;

import com.database.common.service.impl.MailServiceImpl;
import com.database.dto.payment.PaymentReportDTO;
import com.database.common.dto.SendEmailRequestJasper;
import com.database.entity.Payment;
import com.database.mapper.PaymentMapper;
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
public class PaymentReportService {
        private final PaymentRepository paymentRepository;
        private final MailServiceImpl mailService;
        private final PaymentMapper paymentMapper;

        public byte[] generatePaymentReport(Integer paymentId) throws Exception {
            Payment payment = paymentRepository.findById(paymentId).orElseThrow();
            PaymentReportDTO paymentDTO = paymentMapper.toPaymentReportDTO(payment);
            try (InputStream reportStream = getClass().getResourceAsStream(
                            "/report/payment-receipt.jrxml")) {
                if (reportStream == null) {
                    throw new FileNotFoundException("Jasper report template not found");
                }
                JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
                JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(paymentDTO));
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

