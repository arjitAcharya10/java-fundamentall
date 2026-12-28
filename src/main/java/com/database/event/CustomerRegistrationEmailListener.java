package com.database.event;

import com.database.dto.CustomerRegistrationEmailEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class CustomerRegistrationEmailListener {

    private final EmailProcessingService emailProcessingService;

    @Async("emailExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT) //after database transaction has successfully committed.
    public void handleCustomerRegistration(CustomerRegistrationEmailEvent event) {
        emailProcessingService.processEmail(event.emailLogId());
    }
}