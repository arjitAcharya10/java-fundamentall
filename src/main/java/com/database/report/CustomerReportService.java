package com.database.report;

import com.database.entity.Customer;
import com.database.mapper.CustomerMapper;
import com.database.dto.CustomerReportDTO;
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
    private final CustomerMapper customerMapper;

    public byte[] generateCustomerReport(Integer customerId) throws Exception {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        CustomerReportDTO customerDTO = customerMapper.toReportDTO(customer);
        try (InputStream reportStream = getClass().getResourceAsStream("/report/customer-registation.jrxml")) {
            if (reportStream == null) {
                throw new FileNotFoundException("Customer report template not found");
            }
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream); //JRXML report template into a JasperReport object
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(List.of(customerDTO)); //converts your Java DTO object into a data source that JasperReports can read to populate the report template.
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, new HashMap<>(), dataSource); //actual customer data and generates a completed report in memory.
            return JasperExportManager.exportReportToPdf(jasperPrint);
        }
    }
}

