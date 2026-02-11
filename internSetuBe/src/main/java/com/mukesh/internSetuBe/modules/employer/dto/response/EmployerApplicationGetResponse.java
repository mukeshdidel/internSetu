package com.mukesh.internSetuBe.modules.employer.dto.response;

import com.mukesh.internSetuBe.modules.application.enums.ApplicationStatus;
import com.mukesh.internSetuBe.modules.identity.dto.response.StudentResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.CollegeResponse;

import java.time.LocalDateTime;
import java.util.Map;

public record EmployerApplicationGetResponse(
    Long id,
    EmployerInternshipGetResponse internship,
    StudentResponse student,
    String studentEmail,
    LocalDateTime appliedAt,
    ApplicationStatus status,
    String coverLetter,
    String appliedWithResumeUrl,
    Map<String, String> questionResponses,
    String reviewNote,
    LocalDateTime reviewedAt
) {
}
