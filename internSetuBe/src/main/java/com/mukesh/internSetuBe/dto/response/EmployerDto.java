package com.mukesh.internSetuBe.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployerDto {

    private Long id;

    private String linkedinProfile;
}
