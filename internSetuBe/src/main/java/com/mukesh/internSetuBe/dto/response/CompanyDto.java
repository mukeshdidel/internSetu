package com.mukesh.internSetuBe.dto.response;

import com.mukesh.internSetuBe.enums.IndustryType;

public record CompanyDto(
        Long id,
        String name,
        String websiteUrl,
        String location,
        String description,
        IndustryType industryType,
        Boolean isVerified,
        String hrEmail,
        String linkedinProfile
) {}
