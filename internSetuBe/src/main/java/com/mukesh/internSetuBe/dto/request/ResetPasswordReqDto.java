package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResetPasswordReqDto {
    @NotBlank(message = "the reset token is required")
    private String resetToken;

    @Size(min=6, max = 20, message = "password must be of 6 to 20 character long")
    private String password;
}
