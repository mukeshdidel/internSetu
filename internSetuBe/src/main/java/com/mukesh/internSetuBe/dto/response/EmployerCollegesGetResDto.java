package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployerCollegesGetResDto {
    private Long id;

    private String name;

    private String address;

    private String website;

    private String emailDomain;

    private String docs;

    private CompanyCollegeVerificationStatus status;

    private String text;
}
