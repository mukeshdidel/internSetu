package com.mukesh.internSetuBe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AcceptInviteReqDto {
    @NotBlank(message = "token is required")
    private String token;
    @Size(min = 6, max = 20, message = "the password should be of 6 to 20 characters long")
    private String password;
}
