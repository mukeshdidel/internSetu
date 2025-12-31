package com.mukesh.internSetuBe.dto.request;


import lombok.Data;

@Data
public class TeacherIdentityPutReqDto {
    private String employeeId;

    private String designation;

    private String department;

    private String qualification;

    private String specialization;

    private String phoneNumber;

    private String cabinLocation;
}
