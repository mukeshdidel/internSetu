package com.mukesh.internSetuBe.modules.interview.dto.request;

import com.mukesh.internSetuBe.modules.interview.enums.InterviewType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record EmployerInterviewScheduleRequest(
        @NotNull(message = "Application ID is required")
        Long applicationId,

        @NotBlank(message = "Title is required")
        String title,

        @NotNull(message = "Interview type is required")
        InterviewType interviewType,

        @NotNull(message = "Start time is required")
        LocalDateTime startTime,

        @NotNull(message = "End time is required")
        LocalDateTime endTime,

        @NotBlank(message = "Meeting link is required")
        String meetingLink
) {
}
