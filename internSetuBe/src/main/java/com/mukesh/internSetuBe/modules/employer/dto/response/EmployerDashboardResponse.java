package com.mukesh.internSetuBe.modules.employer.dto.response;

public record EmployerDashboardResponse(
        long internshipsTotal,
        long internshipsLive,
        long internshipsPending,
        long internshipsClosed,
        long applicationsTotal,
        long applicationsShortlisted,
        long applicationsInterviewing,
        long applicationsSelected,
        long applicationsRejected,
        long interviewsTotal,
        long interviewsScheduled,
        long interviewsCompleted,
        long interviewsCancelled
) {
}
