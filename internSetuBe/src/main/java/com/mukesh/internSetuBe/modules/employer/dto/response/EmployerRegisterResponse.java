package com.mukesh.internSetuBe.modules.employer.dto.response;

import com.mukesh.internSetuBe.modules.identity.entity.Role;
import java.time.LocalDateTime;

public record EmployerRegisterResponse(
        Long id,
        String email,
        Role role,
        Boolean isActive,
        LocalDateTime createdAt
) {}
