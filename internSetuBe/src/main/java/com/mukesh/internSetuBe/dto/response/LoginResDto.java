package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.models.User;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResDto {
    private String token;
    private User user;
}
