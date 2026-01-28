package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.student.enums.ApplicationStatus;


import java.time.LocalDateTime;
import java.util.Map;

public record StudentApplicationGetResponse(
    Long id,
    StudentInternshipGetResponse internshipPosting,
    LocalDateTime appliedAt,
    ApplicationStatus status,
    String coverLetter,
    String appliedWithResumeUrl, // snapshot of resume at the time of application
    Map<String, String> questionResponses,

    //  teacher review

    Boolean isApproved,
    Long approvedByTeacherId,
    String approvedByTeacherEmail,
    String reviewNote,
    LocalDateTime reviewedAt
) {}