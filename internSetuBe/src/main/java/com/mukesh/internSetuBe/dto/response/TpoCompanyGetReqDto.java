package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import com.mukesh.internSetuBe.enums.IndustryType;
import lombok.Builder;
import lombok.Data;



@Data
@Builder
public class TpoCompanyGetReqDto {

    private Long id;

    private String name;

    private String websiteUrl;

    private String location;

    private String description;

    private IndustryType industryType;

    private Boolean isVerified;

    private String hrEmail;

    private String linkedinProfile;

    private String docs; // provided by company to college

    private CompanyCollegeVerificationStatus status; // college company

    private String text; // college company


}
