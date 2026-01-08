package com.mukesh.internSetuBe.dto.response;

import com.mukesh.internSetuBe.enums.InternshipLocationType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@Builder
public class StudentInternshipGetResDto {
    private Long id;

    private CompanyDto company;

    private String title;

    private String description;

    private Double salary;

    private InternshipLocationType location;

    private String duration;

    private LocalDate startDate;

    private LocalDateTime deadline;

}
