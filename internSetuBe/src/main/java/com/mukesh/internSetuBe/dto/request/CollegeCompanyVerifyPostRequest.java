package com.mukesh.internSetuBe.dto.request;

import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import jakarta.validation.constraints.NotNull;


public record CollegeCompanyVerifyPostRequest(
        @NotNull(message = "Verification status is required")
        CompanyCollegeVerificationStatus status,

        String text
) {}