package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.models.Employer;
import com.mukesh.internSetuBe.modules.identity.dto.response.EmployerResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployerMapper {

    // entity -> dto (Employer -> EmployerResponse)
    EmployerResponse toEmployerResponse(Employer employer);
}
