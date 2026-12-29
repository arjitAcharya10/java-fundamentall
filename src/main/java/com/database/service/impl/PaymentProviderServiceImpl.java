package com.database.service.impl;

import com.database.common.exception.handler.NotFoundException;
import com.database.common.util.ApiResponse;
import com.database.common.util.ResponseUtil;
import com.database.common.util.WebHookSender;
import com.database.dto.payment.UpdatePaymentProviderRequest;
import com.database.entity.PaymentProvider;
import com.database.repository.PaymentProviderRepository;
import com.database.service.PaymentProviderService;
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
        PaymentProvider paymentProvider = paymentProviderRepository.findByUniqueId(request.getUniqueId());
        if (paymentProvider == null) {
            throw new NotFoundException("Payment provider not found");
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
