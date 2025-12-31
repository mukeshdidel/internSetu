package com.mukesh.internSetuBe.dto.request;


import lombok.Data;

@Data
public class TpoIdentityPutReqDto {
    private String employeeId;

    private String designation;

    private String phoneNumber;

    private String cabinLocation;
}
