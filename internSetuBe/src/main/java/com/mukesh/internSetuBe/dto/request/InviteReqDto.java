package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
public class InviteReqDto {
    @Min(1)
    private Long collegeId;
    @NotBlank(message = "the email is required")
    private String email;
}
