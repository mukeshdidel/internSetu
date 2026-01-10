package com.mukesh.internSetuBe.modules.employer.dto.response;

import com.mukesh.internSetuBe.modules.employer.enums.CompanyCollegeVerificationStatus;

public record EmployerCollegesGetResponse(
        Long id,
        String name,
        String address,
        String website,
        String emailDomain,
        String docs,
        CompanyCollegeVerificationStatus status,
        String text
) {}
