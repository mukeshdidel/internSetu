package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.CollegeCompanyVerifyPostRequest;
import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.dto.response.CompanyDto;
import com.mukesh.internSetuBe.dto.response.TpoCompanyGetReqDto;
import com.mukesh.internSetuBe.dto.response.TpoInternshipGetReqDto;
import com.mukesh.internSetuBe.enums.InternshipStatus;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.models.InternshipPosting;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.repository.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.repository.CompanyRepo;
import com.mukesh.internSetuBe.repository.InternshipPostingRepo;
import com.mukesh.internSetuBe.repository.PlacementCellRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TpoService {

    private final UserService userService;
    private final PlacementCellRepo placementCellRepo;
    private final CompanyCollegeVerificationRepo companyCollegeVerificationRepo;
    private final CompanyRepo companyRepo;
    private final InternshipPostingRepo internshipPostingRepo;

    public void updateIdentity(TpoIdentityPutReqDto tpoIdentityPutReqDto) {
        User user = userService.getCurrentUser(User.class);
        PlacementCell tpo = user.getPlacementCellProfile();

        tpo.setPhoneNumber(tpoIdentityPutReqDto.getPhoneNumber());
        tpo.setEmployeeId(tpoIdentityPutReqDto.getEmployeeId());
        tpo.setDesignation(tpoIdentityPutReqDto.getDesignation());
        tpo.setCabinLocation(tpoIdentityPutReqDto.getCabinLocation());

        placementCellRepo.save(tpo);
        return;

    }

    public List<TpoCompanyGetReqDto> getCompanies() {
        User user = userService.getCurrentUser(User.class);

        return user.getPlacementCellProfile().getCollege().getCompanyCollegeVerifications().stream().map(
                companyCollegeVerification ->
                        TpoCompanyGetReqDto
                                .builder()
                                .id(companyCollegeVerification.getCompany().getId())
                                .name(companyCollegeVerification.getCompany().getName())
                                .websiteUrl(companyCollegeVerification.getCompany().getWebsiteUrl())
                                .location(companyCollegeVerification.getCompany().getLocation())
                                .description(companyCollegeVerification.getCompany().getDescription())
                                .industryType(companyCollegeVerification.getCompany().getIndustryType())
                                .isVerified(companyCollegeVerification.getCompany().getIsVerified())
                                .hrEmail(companyCollegeVerification.getCompany().getHrEmail())
                                .linkedinProfile(companyCollegeVerification.getCompany().getLinkedinProfile())
                                .docs(companyCollegeVerification.getDocs())
                                .status(companyCollegeVerification.getStatus())
                                .text(companyCollegeVerification.getText())
                                .build()
        ).toList();
    }

    public void verifyCompany(Long id, @Valid CollegeCompanyVerifyPostRequest collegeCompanyVerifyPostRequest) {
        User user = userService.getCurrentUser(User.class);
        CompanyCollegeVerification companyCollegeVerification = companyCollegeVerificationRepo.findByCollegeAndCompany(
                user.getPlacementCellProfile().getCollege(),
                companyRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("entity not found"))
        ).orElseThrow(()-> new EntityNotFoundException("entity not found"));

        companyCollegeVerification.setStatus(collegeCompanyVerifyPostRequest.getStatus());
        companyCollegeVerification.setText(collegeCompanyVerifyPostRequest.getText());
        companyCollegeVerification.setVerifiedByUser(user);

        companyCollegeVerificationRepo.save(companyCollegeVerification);

        return;
    }

    public List<TpoInternshipGetReqDto> getInternships() {
        User user = userService.getCurrentUser(User.class);

        List<InternshipPosting> internshipPostings = internshipPostingRepo.findByCollege(user.getPlacementCellProfile().getCollege());

        return internshipPostings.stream().map(
                internship ->
                        TpoInternshipGetReqDto
                                .builder()
                                .id(internship.getId())
                                .title(internship.getTitle())
                                .description(internship.getDescription())
                                .salary(internship.getSalary())
                                .location(internship.getLocation())
                                .duration(internship.getDuration())
                                .startDate(internship.getStartDate())
                                .deadline(internship.getDeadline())
                                .status(internship.getStatus())
                                .company(
                                        CompanyDto
                                                .builder()
                                                .id(internship.getCompany().getId())
                                                .name(internship.getCompany().getName())
                                                .websiteUrl(internship.getCompany().getWebsiteUrl())
                                                .location(internship.getCompany().getLocation())
                                                .description(internship.getCompany().getDescription())
                                                .industryType(internship.getCompany().getIndustryType())
                                                .isVerified(internship.getCompany().getIsVerified())
                                                .hrEmail(internship.getCompany().getHrEmail())
                                                .linkedinProfile(internship.getCompany().getLinkedinProfile())
                                                .build()
                                )
                                .build()
        ).toList();

    }

    public void updateInternshipStatus(Long id, InternshipStatus status) {
        User user = userService.getCurrentUser(User.class);
        internshipPostingRepo.updateStatusByIdAndTpo(status, id, user.getPlacementCellProfile().getCollege());
        return;
    }
}
