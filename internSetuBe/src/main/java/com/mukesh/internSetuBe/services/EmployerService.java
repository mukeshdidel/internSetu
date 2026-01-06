package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.EmployerInternshipPostReqDto;
import com.mukesh.internSetuBe.dto.response.EmployerCollegesGetResDto;
import com.mukesh.internSetuBe.enums.InternshipStatus;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.models.InternshipPosting;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import com.mukesh.internSetuBe.repository.InternshipPostingRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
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

    public void postInternship(EmployerInternshipPostReqDto employerInternshipPostReqDto) {
        User user = userService.getCurrentUser(User.class);

        internshipPostingRepo.save(
                InternshipPosting
                        .builder()
                        .company(user.getEmployerProfile().getCompany())
                        .college(
                                collegeRepo.findById(employerInternshipPostReqDto.getCollegeId()).orElseThrow(()-> new EntityNotFoundException("college not found"))
                        )
                        .title(employerInternshipPostReqDto.getTitle())
                        .description(employerInternshipPostReqDto.getDescription())
                        .salary(employerInternshipPostReqDto.getSalary())
                        .location(employerInternshipPostReqDto.getLocation())
                        .duration(employerInternshipPostReqDto.getDuration())
                        .startDate(employerInternshipPostReqDto.getStartDate())
                        .deadline(employerInternshipPostReqDto.getDeadline())
                        .status(InternshipStatus.PENDING)
                        .build()
        );

    }
}
