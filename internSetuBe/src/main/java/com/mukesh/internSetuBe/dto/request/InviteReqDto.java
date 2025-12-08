package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class InviteReqDto {
    @NotBlank(message = "the email is required")
    private String email;
}
