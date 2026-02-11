package com.mukesh.internSetuBe.modules.placementCell.dto.response;

import com.mukesh.internSetuBe.modules.internship.enums.InternshipLocationType;
import com.mukesh.internSetuBe.modules.internship.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TpoInternshipGetResponse(
        Long id,
        CompanyResponse company,
        String title,
        String description,
        Double salary,
        InternshipLocationType location,
        String duration,
        LocalDate startDate,
        LocalDateTime deadline,
        InternshipStatus status
) {}
