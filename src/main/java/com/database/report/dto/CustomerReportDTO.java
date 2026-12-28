package com.database.report.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class CustomerReportDTO {
    private Integer customerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String gender;
    private LocalDate dateOfBirth;
}
