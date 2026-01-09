package com.mukesh.internSetuBe.dto.request;

public record TeacherIdentityPutReqDto(
        String employeeId,
        String designation,
        String department,
        String qualification,
        String specialization,
        String phoneNumber,
        String cabinLocation
) {}
