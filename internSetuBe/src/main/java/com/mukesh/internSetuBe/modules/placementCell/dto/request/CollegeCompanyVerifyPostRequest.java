package com.mukesh.internSetuBe.modules.placementCell.dto.request;

import com.mukesh.internSetuBe.modules.employer.enums.CompanyCollegeVerificationStatus;
import jakarta.validation.constraints.NotNull;


public record CollegeCompanyVerifyPostRequest(
        @NotNull(message = "Verification status is required")
        CompanyCollegeVerificationStatus status,

        String text
) {}