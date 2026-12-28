package com.database.event;

import com.database.dto.CustomerRegistrationEmailEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class CustomerRegistrationEmailListener {

    private final EmailProcessingService emailProcessingService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleCustomerRegistration(CustomerRegistrationEmailEvent event) {
        emailProcessingService.processEmail(event.customerId());
    }
}