package com.database.dto.SendEmailRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SendEmailRequestJasper {
    private String recipient;
    private String subject;
    private String message;
    private String attachmentName;
}
