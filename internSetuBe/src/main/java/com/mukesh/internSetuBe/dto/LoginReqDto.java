package com.mukesh.internSetuBe.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginReqDto {
    private String email;
    private String password;
}
