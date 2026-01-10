package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegesGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.employer.entity.Employer;
import com.mukesh.internSetuBe.modules.identity.dto.response.EmployerResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployerMapper {

    // entity -> dto (Employer -> EmployerResponse)
    EmployerResponse toEmployerResponse(Employer employer);

    // entity list -> dto list (List<CompanyCollegeVerification> -> List<EmployerCollegesGetResponse>)
    @Mapping(source = "college.id", target = "id")
    @Mapping(source = "college.name", target = "name")
    @Mapping(source = "college.address", target = "address")
    @Mapping(source = "college.website", target = "website")
    @Mapping(source = "college.emailDomain", target = "emailDomain")
    EmployerCollegesGetResponse toEmployerCollegeGetResponse(CompanyCollegeVerification entity);

    List<EmployerCollegesGetResponse> toEmployerCollegeGetResponseList(List<CompanyCollegeVerification> entities);
}
