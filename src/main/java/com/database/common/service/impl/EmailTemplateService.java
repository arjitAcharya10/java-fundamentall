package com.database.common.service.impl;


import com.database.entity.Customer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class EmailTemplateService {

    public String generateCustomerRegistrationEmail(Customer customer) throws Exception {
        ClassPathResource resource = new ClassPathResource("/template/customer-registration.mjml");
        String html = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        return html
                .replace("{{customerName}}", escapeHtml(customer.getName()))
                .replace("{{customerId}}", String.valueOf(customer.getId()))
                .replace("{{customerEmail}}", escapeHtml(customer.getEmail()))
                .replace("{{customerPhone}}", escapeHtml(customer.getPhone()))
                .replace("{{customerAddress}}", escapeHtml(customer.getAddress()));
    }

    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
