package com.mukesh.internSetuBe.dto.response;

public record CollegeDto(
        Long id,
        String name,
        String address,
        String website,
        String emailDomain
) {}
