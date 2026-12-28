package com.database.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CustomerReportDTO {
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String gender;
    private LocalDate dateOfBirth;
}
