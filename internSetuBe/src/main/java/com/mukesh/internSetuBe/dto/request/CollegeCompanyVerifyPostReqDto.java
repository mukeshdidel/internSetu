package com.mukesh.internSetuBe.dto.request;


import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import lombok.Data;

@Data
public class CollegeCompanyVerifyPostReqDto {
    private CompanyCollegeVerificationStatus status;
    private String text;
}
