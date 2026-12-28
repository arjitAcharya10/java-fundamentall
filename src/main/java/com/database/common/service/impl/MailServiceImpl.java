package com.database.common.service.impl;

import com.database.common.service.MailService;
import com.database.dto.SendEmailRequest.SendEmailRequest;
import com.database.dto.SendEmailRequest.SendEmailRequestJasper;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class MailServiceImpl implements MailService {
    @Value("${spring.mail.username}")
    private String sender;

    private final JavaMailSender mailSender;

    private static final Logger LOG = LoggerFactory.getLogger(MailServiceImpl.class);

    public MailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }


    @Override
    public void sendEmail(SendEmailRequest request) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        try {
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(sender);
            mimeMessageHelper.setTo(request.getRecipient());
            mimeMessageHelper.setSubject(request.getSubject());
            mimeMessageHelper.setText(request.getMessage(), true);
            mailSender.send(mimeMessage);
            LOG.info("Email successfully sent to {}", request.getRecipient());
        } catch (MessagingException e) {
            LOG.error("Failed to send email", e);
            throw new RuntimeException("Failed to send email at the moment");
        }
    }

    @Override
    public void sendEmail(SendEmailRequestJasper request, byte[] pdf) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        try {
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, StandardCharsets.UTF_8.name());
            mimeMessageHelper.setFrom(sender);
            mimeMessageHelper.setTo(request.getRecipient());
            mimeMessageHelper.setSubject(request.getSubject());
            mimeMessageHelper.setText(request.getMessage(), true);
            if (pdf != null && pdf.length > 0) {
                String fileName = request.getAttachmentName() != null
                        ? request.getAttachmentName()
                        : "report.pdf";

                mimeMessageHelper.addAttachment(fileName, new ByteArrayResource(pdf),
                        "application/pdf");
            }
            mailSender.send(mimeMessage);
            LOG.info("Email with attachment successfully sent to {}", request.getRecipient());
        } catch (MessagingException e) {
            LOG.error("Failed to send email", e);
            throw new RuntimeException("Failed to send email at the moment", e);
        }
    }
}
