package com.mukesh.internSetuBe.dto.response;

import com.mukesh.internSetuBe.dto.response.CollegeDto;
import com.mukesh.internSetuBe.enums.InternshipLocationType;
import com.mukesh.internSetuBe.enums.InternshipStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployerInternshipGetResDto(
        Long id,
        CollegeDto college,
        String title,
        String description,
        Double salary,
        InternshipLocationType location,
        String duration,
        LocalDate startDate,
        LocalDateTime deadline,
        InternshipStatus status
) {}

