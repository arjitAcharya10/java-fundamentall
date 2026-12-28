package com.database.event;

import com.database.entity.EmailLog;
import com.database.enums.EmailStatus;
import com.database.repository.EmailLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EmailRetryScheduler {

    private final EmailLogRepository emailLogRepository;
    private final EmailProcessingService emailProcessingService;

    @Scheduled(fixedDelay = 300000) // 5 minutes
    public void retryEmails() {
        List<EmailLog> emailLogs = emailLogRepository.findTop50ByStatusAndNextRetryAtLessThanEqual(EmailStatus.RETRY, Instant.now());
        for (EmailLog emailLog : emailLogs) {
            emailProcessingService.processEmail(emailLog.getId());
        }
    }
}
