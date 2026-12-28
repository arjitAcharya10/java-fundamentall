package com.database.service.impl;

import com.database.common.ApiResponse;
import com.database.common.ResponseUtil;
import com.database.common.WebHookSender;
import com.database.dto.UpdatePaymentProviderRequest;
import com.database.entity.PaymentProvider;
import com.database.repository.PaymentProviderRepository;
import com.database.service.PaymentProviderService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PaymentProviderServiceImpl implements PaymentProviderService {
    private final PaymentProviderRepository paymentProviderRepository;
    private final WebHookSender webHookSender;

    public PaymentProviderServiceImpl(PaymentProviderRepository paymentProviderRepository, WebHookSender webHookSender) {
        this.paymentProviderRepository = paymentProviderRepository;
        this.webHookSender = webHookSender;
    }


    @Override
    public ApiResponse<?> updatePaymentProvider(UpdatePaymentProviderRequest request) {
        PaymentProvider paymentProvider =
                paymentProviderRepository.findByUniqueId(request.getUniqueId());
        if (paymentProvider == null) {
            throw new RuntimeException("Payment provider not found");
        }
        paymentProvider.setProviderCode(request.getProviderCode());
        paymentProvider.setProviderName(request.getProviderName());
        paymentProvider.setEnabled(request.getEnabled());
        paymentProvider.setIsDefault(request.getIsDefault());
        paymentProvider.setPriority(request.getPriority());

        paymentProviderRepository.save(paymentProvider);
        // 🔔 WEBHOOK TRIGGER (ChatBot or external system)
       webHookSender.sendWebhook(paymentProvider);
        return ResponseUtil.getSuccessResponse("Payment Provider Updated Successfully");
    }
}
