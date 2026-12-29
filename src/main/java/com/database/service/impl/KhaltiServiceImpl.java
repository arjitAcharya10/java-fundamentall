package com.database.service.impl;

import com.database.common.exception.handler.BadRequestException;
import com.database.common.exception.handler.NotFoundException;
import com.database.common.service.PaymentLogService;
import com.database.common.util.ApiResponse;
import com.database.common.util.ResponseUtil;
import com.database.dto.user.CreatePaymentRequest;
import com.database.dto.payment.DeductedPaymentRequest;
import com.database.entity.Customer;
import com.database.entity.Payment;
import com.database.entity.PaymentLog;
import com.database.enums.PaymentStatus;
import com.database.repository.CustomerRepository;
import com.database.repository.PaymentRepository;
import com.database.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service("KHALTI")
@RequiredArgsConstructor
public class KhaltiServiceImpl implements PaymentService {
    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentLogService paymentLogService;

    @Override
    public ApiResponse<?> createPayment(CreatePaymentRequest request) {
        if (request.getBalance() == null || request.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Payment amount must be greater than zero");
        }
        Optional<Customer> customer = customerRepository.findByUniqueId(request.getUniqueId());
        if (customer.isEmpty()) {
            throw new NotFoundException("Customer not found");
        }
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getUniqueId());
        if (payment == null) {
            payment = new Payment();
            payment.setCustomer(customer.get());
            payment.setBalance(request.getBalance());
        } else {
            payment.setBalance(payment.getBalance().add(request.getBalance()));
        }
        paymentRepository.save(payment);
        paymentLogService.createPaymentLog(payment,request.getBalance(),"KHALTI","INCOMING",PaymentStatus.SUCCESS);
        return ResponseUtil.getSuccessResponse("Payment successfully completed :");
    }

    @Override
    @Transactional
    public ApiResponse<?> deductPayment(DeductedPaymentRequest request) {
        if (request.getBalance() == null || request.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Deduction amount must be greater than zero");
        }
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getUniqueId());
        if (payment == null) {
            throw new NotFoundException("Payment not found for customer");
        }
        if (payment.getBalance().compareTo(request.getBalance()) < 0) {
            throw new BadRequestException("Insufficient payment balance");
        }
        payment.setBalance(payment.getBalance().subtract(request.getBalance()));
        paymentRepository.save(payment);
        paymentLogService.createPaymentLog(payment, request.getBalance(), "KHALTI", "OUTGOING", PaymentStatus.SUCCESS);
        return ResponseUtil.getSuccessResponse("Payment successfully deducted.");
    }
}
