package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.models.User;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class LoginResDto {
    private String token;
}
