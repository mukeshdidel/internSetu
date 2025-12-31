package com.mukesh.internSetuBe.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TeacherDto {

    private Long id;

    private String employeeId;

    private String designation;

    private String department;

    private String qualification;

    private String specialization;

    private String phoneNumber;

    private String cabinLocation;

}
