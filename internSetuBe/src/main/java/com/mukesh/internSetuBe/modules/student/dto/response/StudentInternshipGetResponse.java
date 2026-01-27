package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipLocationType;
import com.mukesh.internSetuBe.modules.student.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.student.entity.Skill;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record StudentInternshipGetResponse(
        Long id,
        CompanyResponse company,
        String title,
        String description,
        Double salary,
        InternshipLocationType location,
        String duration,
        LocalDate startDate,
        LocalDateTime deadline,
        List<SkillResponse> requiredSkills,
        List<String> applicationQuestions,
        Boolean hasApplied
) {}
