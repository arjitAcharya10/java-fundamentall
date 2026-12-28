package com.database.service.impl;

import com.database.dto.CreatePaymentRequest;
import com.database.dto.DeductedPaymentRequest;
import com.database.entity.Customer;
import com.database.entity.Payment;
import com.database.entity.PaymentLog;
import com.database.enums.PaymentStatus;
import com.database.repository.CustomerRepository;
import com.database.repository.PaymentLogRepository;
import com.database.repository.PaymentRepository;
import com.database.service.PaymentService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service("LAXMI_SUNRISE")
public class LaxmiSunriseServiceImpl implements PaymentService {
    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentLogRepository paymentLogRepository;

    public LaxmiSunriseServiceImpl(CustomerRepository customerRepository, PaymentRepository paymentRepository, PaymentLogRepository paymentLogRepository) {
        this.customerRepository = customerRepository;
        this.paymentRepository = paymentRepository;
        this.paymentLogRepository = paymentLogRepository;
    }

    @Override
    public Payment createPayment(CreatePaymentRequest request) {
        Optional<Customer> customer = customerRepository.findByUniqueId(request.getUniqueId());
        if (customer.isEmpty()) {
            throw new RuntimeException("Customer not found");
        }
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getUniqueId());
        if (payment == null) {
            payment = new Payment();
            payment.setCustomer(customer.get());
            payment.setBalance(request.getBalance());
        } else {
            payment.setBalance(payment.getBalance().add(request.getBalance()));
        }
        Payment newPayment= paymentRepository.save(payment);
        PaymentLog log = new PaymentLog();
        log.setPayment(newPayment);
        log.setAmount(request.getBalance());
        log.setPaymentMethod("LAXMI_SUNRISE");
        log.setPaymentCase("INCOMING");
        log.setTransactionUuid(UUID.randomUUID().toString());
        log.setStatus(PaymentStatus.SUCCESS);
        log.setCreatedAt(LocalDateTime.now());
        paymentLogRepository.save(log);
        return newPayment;
    }

    @Override
    public Payment deductPayment(DeductedPaymentRequest request) {
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getUniqueId());
        if (payment == null) {
            throw new RuntimeException("Payment not found for customer");
        }
        if (request.getBalance() == null ||
                request.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deduction amount must be greater than zero");
        }
        payment.setBalance(payment.getBalance().subtract(request.getBalance()));
        Payment savedPayment= paymentRepository.save(payment);
        PaymentLog log = new PaymentLog();
        log.setPayment(savedPayment);
        log.setAmount(request.getBalance());
        log.setPaymentMethod("LAXMI_SUNRISE");
        log.setPaymentCase("OUTGOING");
        log.setTransactionUuid(UUID.randomUUID().toString());
        log.setStatus(PaymentStatus.SUCCESS);
        log.setCreatedAt(LocalDateTime.now());
        paymentLogRepository.save(log);
        return savedPayment;
    }
}
