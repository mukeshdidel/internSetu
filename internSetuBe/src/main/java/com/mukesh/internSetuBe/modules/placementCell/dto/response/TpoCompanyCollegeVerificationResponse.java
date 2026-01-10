package com.mukesh.internSetuBe.modules.placementCell.dto.response;

import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;
import com.mukesh.internSetuBe.modules.employer.enums.CompanyCollegeVerificationStatus;

public record TpoCompanyCollegeVerificationResponse(
        CompanyResponse company,
        String docs,
        CompanyCollegeVerificationStatus status,
        String text
) {}
