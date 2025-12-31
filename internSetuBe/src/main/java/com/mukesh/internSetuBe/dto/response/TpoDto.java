package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TpoDto {
    private Long id;
    private String employeeId;
    private String designation;
    private String phoneNumber;
    private String cabinLocation;
}
