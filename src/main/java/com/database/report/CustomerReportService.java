package com.database.report;

import com.database.report.dto.CustomerReportDTO;
import com.database.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

import java.io.InputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerReportService {

    private final CustomerRepository customerRepository;

    public byte[] generateCustomerReport(Integer customerId) throws Exception {
        CustomerReportDTO customer = customerRepository.findCustomerReport(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
        try (InputStream reportStream = getClass().getResourceAsStream("/report/customer-registation.jrxml")) {
            if (reportStream == null) {
                throw new FileNotFoundException(
                        "Customer report template not found");
            }
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(customer));
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource);
            return JasperExportManager.exportReportToPdf(jasperPrint);
        }
    }
}

