package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.request.CompanyCollegeVerificationPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegesGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.Company;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.TpoCompanyCollegeVerificationResponse;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                CompanyMapper.class
        }
)
public interface CompanyCollegeVerificationMapper {

    // dto -> entity (CompanyCollegeVerificationPostRequest -> CompanyCollegeVerification)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "college", source = "college")
    @Mapping(target = "company", source = "company")
    @Mapping(target = "status", constant = "PENDING")
    CompanyCollegeVerification toEntity(CompanyCollegeVerificationPostRequest request, College college, Company company);


    // entity -> dto (CompanyCollegeVerification -> CompanyCollegeVerificationGetResponse)
    @Mapping(source = "college.id", target = "id")
    @Mapping(source = "college.name", target = "name")
    @Mapping(source = "college.address", target = "address")
    @Mapping(source = "college.website", target = "website")
    @Mapping(source = "college.emailDomain", target = "emailDomain")
    EmployerCollegesGetResponse toEmployerCollegesGetResponse(CompanyCollegeVerification entity);


    // entity -> dto(CompanyCollegeVerification -> TpoCompanyCollegeVerificationResponse)
    TpoCompanyCollegeVerificationResponse toTpoCompanyCollegeVerificationResponse(CompanyCollegeVerification entity);
    List<TpoCompanyCollegeVerificationResponse> toTpoCompanyCollegeVerificationResponse(List<CompanyCollegeVerification> entities);



}
