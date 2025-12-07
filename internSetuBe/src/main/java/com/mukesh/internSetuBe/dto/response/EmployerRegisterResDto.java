package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.Role;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class EmployerRegisterResDto {
    private Long id;
    private String email;
    private Role role;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
