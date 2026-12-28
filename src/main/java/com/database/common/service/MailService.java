package com.database.common.service;

import com.database.common.dto.SendEmailRequest;
import com.database.common.dto.SendEmailRequestJasper;

public interface MailService {
    void sendEmail(SendEmailRequest request);
    void sendEmail(SendEmailRequestJasper request, byte[] pdf);
}
