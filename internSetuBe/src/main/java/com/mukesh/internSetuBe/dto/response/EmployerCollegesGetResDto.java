package com.mukesh.internSetuBe.dto.response;

import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;

public record EmployerCollegesGetResDto(
        Long id,
        String name,
        String address,
        String website,
        String emailDomain,
        String docs,
        CompanyCollegeVerificationStatus status,
        String text
) {}
