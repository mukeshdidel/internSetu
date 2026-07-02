package com.mukesh.internSetuBe.modules.student.dto.response;

public record StudentDashboardResponse(
        long availableInternships,
        long appliedInternships,
        long shortlistedApplications,
        long interviewingApplications,
        long selectedApplications,
        long rejectedApplications,
        long upcomingInterviews
) {
}
