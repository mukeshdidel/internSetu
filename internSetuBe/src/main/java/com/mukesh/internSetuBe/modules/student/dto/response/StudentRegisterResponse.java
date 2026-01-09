package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.modules.identity.entity.Role;
import java.time.LocalDateTime;

public record StudentRegisterResponse(
        Long id,
        String email,
        Role role,
        Boolean isActive,
        LocalDateTime createdAt
) {}
