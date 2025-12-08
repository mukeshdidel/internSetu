package com.mukesh.internSetuBe.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
public class CollegeRegisterReqDto {
    @NotBlank(message = "college name is required")
    private String name;

    private String address;

    private String website;
    @NotBlank(message = "college domain is required")
    private String emailDomain;
}
