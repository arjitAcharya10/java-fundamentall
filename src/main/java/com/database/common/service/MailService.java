package com.database.common.service;

import com.database.dto.SendEmailRequest.SendEmailRequest;
import com.database.dto.SendEmailRequest.SendEmailRequestJasper;

public interface MailService {
    void sendEmail(SendEmailRequest request);
    void sendEmail(SendEmailRequestJasper request, byte[] pdf);
}
