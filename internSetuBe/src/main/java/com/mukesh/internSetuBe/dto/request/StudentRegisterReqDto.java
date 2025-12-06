package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRegisterReqDto {

    @Email(message = "please enter a valid email")
    @NotBlank(message = "email is required")
    private String email;

    @Size(min=6, max = 20, message = "password must be of 6 to 20 character long")
    private String password;

    @NotNull(message = "collegeId is required")
    @Min(value = 1, message = "collegeId must be greater than 0")
    private Long collegeId;


    @NotBlank(message = "PRN is required")
    private String prn;

}
