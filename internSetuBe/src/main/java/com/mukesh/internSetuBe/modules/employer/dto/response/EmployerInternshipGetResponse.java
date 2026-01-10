package com.mukesh.internSetuBe.modules.employer.dto.response;

import com.mukesh.internSetuBe.modules.placementCell.dto.response.CollegeResponse;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipLocationType;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployerInternshipGetResponse(
        Long id,
        CollegeResponse college,
        String title,
        String description,
        Double salary,
        InternshipLocationType location,
        String duration,
        LocalDate startDate,
        LocalDateTime deadline,
        InternshipStatus status
) {}

