package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProjectPostResDto {
    private Long id;
    private String name;
    private String description;
}
