package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.CompanyCollegeVerificationPostRequest;
import com.mukesh.internSetuBe.dto.response.EmployerCollegesGetResDto;
import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.models.Company;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import com.mukesh.internSetuBe.repository.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.repository.CompanyRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HrService {

    private final UserService userService;
    private final CompanyRepo companyRepo;
    private final CollegeRepo collegeRepo;
    private final CompanyCollegeVerificationRepo companyCollegeVerificationRepo;

    public EmployerCollegesGetResDto verificationRequestToCollege(CompanyCollegeVerificationPostRequest companyCollegeVerificationPostRequest) {
        User user = userService.getCurrentUser(User.class);

        Company company = companyRepo.findByHrEmail(user.getEmail()).orElseThrow(()-> new EntityNotFoundException("company not found with hr"));
        College college = collegeRepo.findById(companyCollegeVerificationPostRequest.getCollegeId()).orElseThrow(()-> new EntityNotFoundException("college not found"));

        CompanyCollegeVerification companyCollegeVerification = companyCollegeVerificationRepo.save(
                CompanyCollegeVerification
                        .builder()
                        .college(college)
                        .company(company)
                        .docs(companyCollegeVerificationPostRequest.getDocs())
                        .status(CompanyCollegeVerificationStatus.PENDING)
                        .build()
        );
        return EmployerCollegesGetResDto
                .builder()
                .id(companyCollegeVerification.getCollege().getId())
                .name(companyCollegeVerification.getCollege().getName())
                .address(companyCollegeVerification.getCollege().getAddress())
                .website(companyCollegeVerification.getCollege().getWebsite())
                .emailDomain(companyCollegeVerification.getCollege().getEmailDomain())
                .docs(companyCollegeVerification.getDocs())
                .status(companyCollegeVerification.getStatus())
                .text(companyCollegeVerification.getText())
                .build();

    }
}
