package com.mukesh.internSetuBe.modules.placementCell.dto.response;

public record TpoDashboardResponse(
        long internshipsTotal,
        long internshipsLive,
        long internshipsPending,
        long internshipsClosed,
        long companyRequestsTotal,
        long companyRequestsPending,
        long companyRequestsApproved,
        long companyRequestsRejected,
        long companyRequestsBlacklisted
) {
}
