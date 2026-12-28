package com.database.service.impl;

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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Optional;

@Service("KUMARI")
@RequiredArgsConstructor
public class KumariServiceImpl implements PaymentService {
    private final CustomerRepository customerRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentLogService paymentLogService;



    @Override
    public ApiResponse<?> createPayment(CreatePaymentRequest request) {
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
        paymentRepository.save(payment);
        paymentLogService.createPaymentLog(payment,request.getBalance(),"KUMARI","INCOMING",PaymentStatus.SUCCESS);
        return ResponseUtil.getSuccessResponse( "Payment successfully completed :");
    }

    @Override
    public ApiResponse<?> deductPayment(DeductedPaymentRequest request) {
        Payment payment = paymentRepository.findByCustomerUniqueId(request.getUniqueId());
        if (payment == null) {
            throw new RuntimeException("Payment not found for customer");
        }
        if (request.getBalance() == null ||
                request.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Deduction amount must be greater than zero");
        }
        payment.setBalance(payment.getBalance().subtract(request.getBalance()));
        paymentRepository.save(payment);
        paymentLogService.createPaymentLog(payment,request.getBalance(),"KUMARI","OUTGOING",PaymentStatus.SUCCESS);
        return ResponseUtil.getSuccessResponse( "Payment successfully deducted :");
    }
}
