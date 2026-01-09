package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.dto.response.CompanyDto;
import com.mukesh.internSetuBe.enums.InternshipLocationType;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record StudentInternshipGetResDto(
        Long id,
        CompanyDto company,
        String title,
        String description,
        Double salary,
        InternshipLocationType location,
        String duration,
        LocalDate startDate,
        LocalDateTime deadline
) {}
