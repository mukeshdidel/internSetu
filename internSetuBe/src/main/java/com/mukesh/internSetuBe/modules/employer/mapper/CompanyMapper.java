package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;
import com.mukesh.internSetuBe.modules.employer.entity.Company;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    // entity -> dto (Company -> CompanyResponse)
    CompanyResponse toResponse(Company company);

}
