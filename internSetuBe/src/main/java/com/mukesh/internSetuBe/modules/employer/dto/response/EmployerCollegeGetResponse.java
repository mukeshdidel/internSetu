package com.mukesh.internSetuBe.modules.employer.dto.response;

import com.mukesh.internSetuBe.modules.employer.enums.CompanyCollegeVerificationStatus;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.CollegeResponse;

public record EmployerCollegeGetResponse(
        CollegeResponse college,
        String docs,
        CompanyCollegeVerificationStatus status,
        String text
) {}
