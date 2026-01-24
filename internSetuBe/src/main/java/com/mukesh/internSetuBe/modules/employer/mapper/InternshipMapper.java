package com.mukesh.internSetuBe.modules.employer.mapper;


import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.Company;
import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.TpoInternshipGetResponse;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import com.mukesh.internSetuBe.modules.placementCell.mapper.CollegeMapper;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentInternshipGetResponse;
import com.mukesh.internSetuBe.modules.student.entity.Skill;
import org.mapstruct.Context;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
                CollegeMapper.class,
                CompanyMapper.class
        }
)
public interface InternshipMapper {

    // dto -> entity (InternshipRequestDto -> Internship)

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "company", source = "company")
    @Mapping(target = "college", source = "college")
    @Mapping(target = "description", source = "request.description")
    @Mapping(target = "location", source = "request.location")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "applications", ignore = true)
    @Mapping(target = "requiredSkills", source = "requiredSkills")
    InternshipPosting toInternshipPosting(EmployerInternshipPostRequest request, College college, Company company, List<Skill> requiredSkills);


    // entity -> dto (Internship -> EmployerInternshipGetResponse)
    @Mapping(target = "college", source = "college")
    EmployerInternshipGetResponse toEmployerInternshipGetResponse(InternshipPosting internshipPosting);
    List<EmployerInternshipGetResponse> toEmployerInternshipGetResponseList(List<InternshipPosting> internshipPostings);

    // entity -> dto (Internship -> TpoInternshipGetResponse)
    @Mapping(target = "company", source = "company")
    TpoInternshipGetResponse toTpoInternshipGetResponse(InternshipPosting internshipPosting);
    List<TpoInternshipGetResponse> toTpoInternshipGetResponseList(List<InternshipPosting> internshipPostings);

    // entity -> dto (Internship -> StudentInternshipGetResponse)
    @Mapping(target = "company", source = "company")
    @Mapping(target = "requiredSkills", source = "requiredSkills")
    StudentInternshipGetResponse toStudentInternshipGetResponse(InternshipPosting internshipPosting);
    List<StudentInternshipGetResponse> toStudentInternshipGetResponseList(List<InternshipPosting> internshipPostings);

}
