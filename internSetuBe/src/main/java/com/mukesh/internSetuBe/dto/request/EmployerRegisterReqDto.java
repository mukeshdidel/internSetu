package com.mukesh.internSetuBe.dto.request;


import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployerRegisterReqDto {
    @Email(message = "Please enter a valid email address")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
    @NotBlank(message = "Password is required")
    private String password;

    @NotBlank(message = "Company name is required")
    private String companyName;

    @NotBlank(message = "Website URL is required")
    private String websiteUrl;

    @NotBlank(message = "CIN number is required")
    private String cinNumber;

    @NotBlank(message = "Contact person name is required")
    private String contactPersonName;

    @NotBlank(message = "Designation is required")
    private String designation;

    @NotBlank(message = "Contact phone number is required")
    private String contactPhone;

}
