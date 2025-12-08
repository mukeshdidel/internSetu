package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CollegeAdminInviteReqDto {
    @NotNull(message = "the college id is required")
    private Long collegeId;
    @NotBlank(message = "the email is required")
    private String email;
}
