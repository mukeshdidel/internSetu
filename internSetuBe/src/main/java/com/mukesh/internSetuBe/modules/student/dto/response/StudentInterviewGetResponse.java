package com.mukesh.internSetuBe.modules.student.dto.response;

import com.mukesh.internSetuBe.modules.application.dto.response.StudentApplicationGetResponse;
import com.mukesh.internSetuBe.modules.interview.enums.InterviewType;
import com.mukesh.internSetuBe.modules.interview.enums.ScheduleStatus;

import java.time.LocalDateTime;

public record StudentInterviewGetResponse(
		Long id,
		StudentApplicationGetResponse application,
		String title,
		InterviewType interviewType,
		LocalDateTime startTime,
		LocalDateTime endTime,
		String meetingLink,
		String meetingNotes,
		ScheduleStatus scheduleStatus,
		LocalDateTime createdAt
) {
}
