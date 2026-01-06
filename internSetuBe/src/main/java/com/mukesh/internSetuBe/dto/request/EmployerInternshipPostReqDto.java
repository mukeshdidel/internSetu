package com.mukesh.internSetuBe.dto.request;


import com.mukesh.internSetuBe.enums.InternshipLocationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EmployerInternshipPostReqDto {

    @NotNull(message = "college is required")
    private Long collegeId;

    @NotBlank(message = "title is required")
    private String title;

    private String description;

    private Double salary;

    private InternshipLocationType location;

    private String duration;

    private LocalDate startDate;

    private LocalDateTime deadline;
}