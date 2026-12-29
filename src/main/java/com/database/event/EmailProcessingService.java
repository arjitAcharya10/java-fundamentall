package com.database.event;

import com.database.common.exception.handler.NotFoundException;
import com.database.common.service.MailService;
import com.database.common.service.impl.EmailTemplateService;
import com.database.common.dto.SendEmailRequest;
import com.database.entity.EmailLog;
import com.database.enums.EmailStatus;
import com.database.repository.EmailLogRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailProcessingService {

    private final EmailLogRepository emailLogRepository;
    private final MailService mailService;
    private final EmailSettingsService emailSettingsService;
    private final EmailTemplateService emailTemplateService;

    @Async("emailExecutor") //The application starts the task and continues its work without waiting for that task to complete.
    @Transactional
    public void processEmail(Integer emailLogId) {
        EmailLog emailLog = emailLogRepository.findWithCustomerById(emailLogId)
                .orElseThrow(() -> new NotFoundException("Email log not found"));

        try {
            emailLog.setStatus(EmailStatus.PROCESSING);
            emailLog.setLastAttemptAt(Instant.now());
            emailLogRepository.save(emailLog);

            String html = emailTemplateService.generateCustomerRegistrationEmail(emailLog.getCustomer());

            SendEmailRequest request = new SendEmailRequest();
            request.setRecipient(emailLog.getRecipient());
            request.setSubject(emailLog.getSubject());
            request.setMessage(html);

            mailService.sendEmail(request);
            emailLog.setStatus(EmailStatus.DELIVERED);
            emailLog.setErrorMessage(null);
            emailLogRepository.save(emailLog);
            log.info("Email accepted by provider. EmailLog ID: {}", emailLogId);
        } catch (Exception exception) {
            handleEmailFailure(emailLog, exception);
        }
    }

    private void handleEmailFailure(EmailLog emailLog, Exception exception) {
        int maxRetries = emailSettingsService.getMaxRetries();
        int retryDelaySeconds = emailSettingsService.getRetryDelaySeconds();
        if (isRetryable(exception)
                && emailLog.getRetryCount() < maxRetries) { //no max reply then go to retry set otherwise failed
            emailLog.setRetryCount(emailLog.getRetryCount() + 1);
            emailLog.setStatus(EmailStatus.RETRY);
            emailLog.setNextRetryAt(Instant.now().plusSeconds(retryDelaySeconds));
        } else {
            emailLog.setStatus(EmailStatus.FAILED);
        }
        emailLog.setErrorMessage(exception.getMessage());
        emailLogRepository.save(emailLog);
        log.error("Email processing failed. EmailLog ID: {}", emailLog.getId(), exception);
    }

    private boolean isRetryable(Exception exception) {
        return true;
    }
}