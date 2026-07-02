package com.mukesh.internSetuBe.modules.teacher.dto.response;

public record TeacherDashboardResponse(
        long internshipsVisible,
        long applicationsTotal,
        long applicationsApproved,
        long applicationsPendingReview,
        long applicationsRejected
) {
}
