package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.Company;
import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import com.mukesh.internSetuBe.modules.placementCell.mapper.CollegeMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                CollegeMapper.class
        }
)
public interface InternshipMapper {

    // dto -> entity (InternshipRequestDto -> Internship)

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "company", source = "company")
    @Mapping(target = "college", source = "college")
    InternshipPosting toInternshipPosting(EmployerInternshipPostRequest employerInternshipPostRequest, College college, Company company);


    // entity -> dto (Internship -> EmployerInternshipGetResponse)
    EmployerInternshipGetResponse toEmployerInternshipGetResponse(InternshipPosting internshipPosting);
    List<EmployerInternshipGetResponse> toEmployerInternshipGetResponseList(List<InternshipPosting> internshipPostings);


}
