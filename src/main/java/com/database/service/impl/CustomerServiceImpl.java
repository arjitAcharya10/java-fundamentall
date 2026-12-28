package com.database.service.impl;

import com.database.common.ApiResponse;
import com.database.common.ResponseUtil;
import com.database.common.service.MailService;
import com.database.common.service.impl.EmailTemplateService;
import com.database.dto.CreateCustomerRequest;
import com.database.dto.CustomerRegistrationEmailEvent;
import com.database.dto.SendEmailRequest.SendEmailRequest;
import com.database.dto.SendEmailRequest.SendEmailRequestJasper;
import com.database.entity.Customer;
import com.database.entity.EmailLog;
import com.database.enums.EmailStatus;
import com.database.report.CustomerReportService;
import com.database.repository.CustomerRepository;
import com.database.repository.EmailLogRepository;
import com.database.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventPublicationInterceptor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;
import org.slf4j.MDC;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);


    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailLogRepository emailLogRepository;
    private final ApplicationEventPublisher eventPublisher;


//    @Override
//    public Customer createCustomer(CreateCustomerRequest request) {
//        Customer customer = new Customer();
//        customer.setName(request.getName());
//        customer.setUniqueId(UUID.randomUUID().toString());
//        customer.setGender(request.getGender());
//        customer.setAddress(request.getAddress());
//        customer.setDateOfBirth(request.getDateOfBirth());
//        customer.setEmail(request.getEmail());
//        customer.setPhone(request.getPhone());
//        customer.setCreatedAt(LocalDateTime.now());
//        customer.setUpdatedAt(LocalDateTime.now());
//        customer.setPassword(passwordEncoder.encode(request.getPassword()));
//        Customer savedCustomer = customerRepository.save(customer);
//        try {
//            byte[] pdf = customerReportService.generateCustomerReport(savedCustomer.getId());
//            SendEmailRequestJasper emailRequest = getSendEmailRequestJasper(savedCustomer);
//            // 3. Send email
//            mailService.sendEmail(emailRequest, pdf);
//        } catch (Exception e) {
//            log.error("Customer registered, but registration email failed. Customer ID: {}", savedCustomer.getId(), e);
//        }
//        return savedCustomer;
//    }
//
//    private static SendEmailRequestJasper getSendEmailRequestJasper(Customer savedCustomer) {
//        SendEmailRequestJasper emailRequest = new SendEmailRequestJasper();
//        emailRequest.setRecipient(savedCustomer.getEmail());
//        emailRequest.setSubject("Customer Registration Successful");
//        emailRequest.setMessage(
//                "<h2>Welcome to Cosmotech International!</h2>" +
//                        "<p>Dear " + savedCustomer.getName() + ",</p>" +
//                        "<p>Your customer registration was successful.</p>" +
//                        "<p>Please find your registration details attached.</p>" +
//                        "<br><p>Thank you for choosing us.</p>");
//
//        emailRequest.setAttachmentName("customer-registration.pdf");
//        return emailRequest;
//    }











    @Override
    @Transactional
    public ApiResponse<?> createCustomer(CreateCustomerRequest request) {
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setUniqueId(UUID.randomUUID().toString());
        customer.setGender(request.getGender());
        customer.setAddress(request.getAddress());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setCreatedAt(LocalDateTime.now());
        customer.setUpdatedAt(LocalDateTime.now());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));
        Customer savedCustomer = customerRepository.save(customer);

        EmailLog emailLog = new EmailLog();
        emailLog.setUniqueId(UUID.randomUUID().toString());
        emailLog.setCustomer(savedCustomer);
        emailLog.setRecipient(savedCustomer.getEmail());
        emailLog.setSubject("Customer Registration Successful");
        emailLog.setStatus(EmailStatus.PENDING);
        emailLogRepository.save(emailLog);

        eventPublisher.publishEvent(new CustomerRegistrationEmailEvent(savedCustomer.getId()));

        return ResponseUtil.getSuccessResponse("Customer Registration Successful.");
    }



















}
// MDC.put("requestId", customer.getName());
//        MDC.put("userId", customer.getUniqueId());
//
//        logger.info("Testing logging configuration");
//
//        MDC.clear();
//
//        logger.trace("Entering customer method");
//
//        logger.debug("Customer ID: {}", customer.getId());
//
//        logger.info("Customer created successfully");
//
//        logger.warn("Customer email already exists");
//
//        logger.error("Unable to create customer");
