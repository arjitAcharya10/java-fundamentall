package com.database.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CreateCustomerRequest {
    @NotBlank(message = "Name is Required")
    private String name;
    @NotBlank(message = "Email is Required")
    private String email;
    @NotBlank(message = "Phone is Required")
    private String phone;
    @NotBlank(message = "Address is Required")
    private String address;
    @NotBlank(message = "Gender is Required")
    private String gender;
    @NotBlank(message = "DateOfBirth is Required")
    private LocalDate dateOfBirth;
    @NotBlank(message = "Password is Required")
    private String password;
}
