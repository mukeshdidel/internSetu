package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectPostReqDto {
    @NotBlank(message = "name is required")
    private String name;
    private String description;
}
