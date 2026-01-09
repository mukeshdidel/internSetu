package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.dto.response.CollegeDto;
import com.mukesh.internSetuBe.dto.response.EmployerCollegesGetResDto;
import com.mukesh.internSetuBe.dto.response.EmployerInternshipGetResDto;
import com.mukesh.internSetuBe.enums.InternshipStatus;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.models.InternshipPosting;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import com.mukesh.internSetuBe.repository.InternshipPostingRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployerService {

    private final UserService userService;
    private final InternshipPostingRepo internshipPostingRepo;
    private final CollegeRepo collegeRepo;


    public List<EmployerCollegesGetResDto> getColleges() {
        User user =  userService.getCurrentUser(User.class);

        List<CompanyCollegeVerification> companyCollegeVerifications = user.getEmployerProfile().getCompany().getCompanyCollegeVerifications();

        return companyCollegeVerifications.stream().map(companyCollegeVerification ->
                    EmployerCollegesGetResDto
                            .builder()
                            .id(companyCollegeVerification.getCollege().getId())
                            .name(companyCollegeVerification.getCollege().getName())
                            .address(companyCollegeVerification.getCollege().getAddress())
                            .website(companyCollegeVerification.getCollege().getWebsite())
                            .emailDomain(companyCollegeVerification.getCollege().getEmailDomain())
                            .docs(companyCollegeVerification.getDocs())
                            .status(companyCollegeVerification.getStatus())
                            .text(companyCollegeVerification.getText())
                            .build()
                ).toList();
    }

    public void postInternship(EmployerInternshipPostRequest employerInternshipPostRequest) {
        User user = userService.getCurrentUser(User.class);

        internshipPostingRepo.save(
                InternshipPosting
                        .builder()
                        .company(user.getEmployerProfile().getCompany())
                        .college(
                                collegeRepo.findById(employerInternshipPostRequest.getCollegeId()).orElseThrow(()-> new EntityNotFoundException("college not found"))
                        )
                        .title(employerInternshipPostRequest.getTitle())
                        .description(employerInternshipPostRequest.getDescription())
                        .salary(employerInternshipPostRequest.getSalary())
                        .location(employerInternshipPostRequest.getLocation())
                        .duration(employerInternshipPostRequest.getDuration())
                        .startDate(employerInternshipPostRequest.getStartDate())
                        .deadline(employerInternshipPostRequest.getDeadline())
                        .status(InternshipStatus.PENDING)
                        .build()
        );

    }

    public List<EmployerInternshipGetResDto> getInternships() {
        User user = userService.getCurrentUser(User.class);

        return user.getEmployerProfile().getCompany().getInternshipPostings()
                .stream().map(
                        internshipPosting ->
                           EmployerInternshipGetResDto
                                   .builder()
                                   .id(internshipPosting.getId())
                                   .college(
                                           CollegeDto
                                                   .builder()
                                                   .id(internshipPosting.getCollege().getId())
                                                   .name(internshipPosting.getCollege().getName())
                                                   .address(internshipPosting.getCollege().getAddress())
                                                   .website(internshipPosting.getCollege().getWebsite())
                                                   .emailDomain(internshipPosting.getCollege().getEmailDomain())
                                                   .build()
                                   )
                                   .title(internshipPosting.getTitle())
                                   .description(internshipPosting.getDescription())
                                   .salary(internshipPosting.getSalary())
                                   .location(internshipPosting.getLocation())
                                   .deadline(internshipPosting.getDeadline())
                                   .duration(internshipPosting.getDuration())
                                   .startDate(internshipPosting.getStartDate())
                                   .status(internshipPosting.getStatus())
                                   .build()
                ).toList();
    }
}
