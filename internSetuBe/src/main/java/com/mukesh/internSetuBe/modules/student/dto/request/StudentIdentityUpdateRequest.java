package com.mukesh.internSetuBe.modules.student.dto.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record StudentIdentityUpdateRequest(
        @NotBlank(message = "prn is required")
        String prn,
        String phoneNumber,
        String gender,
        LocalDate dateOfBirth,
        String graduationYear,
        String course,
        String branch,
        String panel,
        String resumeLink
) {}
