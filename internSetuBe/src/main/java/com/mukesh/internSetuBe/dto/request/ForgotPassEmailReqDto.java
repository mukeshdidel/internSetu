package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ForgotPassEmailReqDto {

    @Email(message = "email is not valid")
    @NotBlank(message = "email is required")
    private String email;
}
