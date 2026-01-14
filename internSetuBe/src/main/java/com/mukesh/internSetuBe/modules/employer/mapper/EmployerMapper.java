package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegeGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.employer.entity.Employer;
import com.mukesh.internSetuBe.modules.identity.dto.response.EmployerResponse;
import com.mukesh.internSetuBe.modules.placementCell.mapper.CollegeMapper;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                CompanyCollegeVerificationMapper.class
        }
)
public interface EmployerMapper {

    // entity -> dto (Employer -> EmployerResponse)
    EmployerResponse toEmployerResponse(Employer employer);

}
