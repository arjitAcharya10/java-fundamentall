package com.database.service.impl;

import com.database.common.exception.handler.BadRequestException;
import com.database.entity.PaymentProvider;
import com.database.repository.PaymentProviderRepository;
import com.database.service.PaymentHelperService;
import com.database.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentServiceHelperImpl implements PaymentHelperService {
    private final PaymentProviderRepository paymentProviderRepository;
    private final Map<String, PaymentService> paymentServices;


    @Override
    public PaymentService getPaymentService(String transferType, BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Amount must be greater than zero");
        }
        String providerCode;
        if (transferType != null && !transferType.isBlank()) {
            providerCode = transferType.trim().toUpperCase(Locale.ROOT);
        } else if (amount.compareTo(new BigDecimal("1000")) < 0) {
            providerCode = "KHALTI";
        } else {
            PaymentProvider defaultProvider = paymentProviderRepository.findFirstByIsDefaultTrue().orElseThrow(() ->
                    new BadRequestException("No enabled default payment provider available"));
            providerCode = defaultProvider.getProviderCode();
        }
        PaymentProvider selectedProvider = paymentProviderRepository.findByProviderCodeAndEnabledTrue(providerCode).orElseThrow(() ->
                new BadRequestException("Payment provider is invalid or disabled: " + providerCode));
        PaymentService paymentService = paymentServices.get(selectedProvider.getProviderCode());
        if (paymentService == null) {
            throw new BadRequestException("Payment service implementation not found: " + selectedProvider.getProviderCode());
        }
        return paymentService;
    }
}
