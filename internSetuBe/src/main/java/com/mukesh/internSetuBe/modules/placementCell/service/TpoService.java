package com.mukesh.internSetuBe.modules.placementCell.service;


import com.mukesh.internSetuBe.modules.employer.mapper.CompanyCollegeVerificationMapper;
import com.mukesh.internSetuBe.modules.identity.entity.UserRepo;
import com.mukesh.internSetuBe.modules.placementCell.dto.request.CollegeCompanyVerifyPostRequest;
import com.mukesh.internSetuBe.modules.placementCell.dto.request.TpoIdentityPutRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.TpoCompanyCollegeVerificationResponse;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.TpoInternshipGetReqDto;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.placementCell.entity.PlacementCell;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyRepo;
import com.mukesh.internSetuBe.modules.employer.repo.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.placementCell.entity.PlacementCellRepo;
import com.mukesh.internSetuBe.modules.placementCell.mapper.PlacementCellMapper;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TpoService {

    // services
    private final UserService userService;


    // repos
    private final PlacementCellRepo placementCellRepo;
    private final CompanyCollegeVerificationRepo companyCollegeVerificationRepo;
    private final CompanyRepo companyRepo;
    private final InternshipPostingRepo internshipPostingRepo;
    private final UserRepo userRepo;

    // mappers
    private final PlacementCellMapper placementCellMapper;
    private final CompanyCollegeVerificationMapper companyCollegeVerificationMapper;


    public void updateIdentity(TpoIdentityPutRequest tpoIdentityPutRequest) {
        Long userId = userService.getCurrentUserId();
        PlacementCell tpo = placementCellRepo.findById(userId)
                .orElseThrow(()-> new EntityNotFoundException("TPO not found"));

        placementCellMapper.update(tpoIdentityPutRequest, tpo);
        placementCellRepo.save(tpo);
        return;

    }

    public List<TpoCompanyCollegeVerificationResponse> getCompanies() {

        Long userId = userService.getCurrentUserId();
        List<CompanyCollegeVerification> verifications = companyCollegeVerificationRepo.findByPlacementCellUserId(userId);

        return companyCollegeVerificationMapper.toTpoCompanyCollegeVerificationResponse(verifications);
    }

    public void verifyCompany(Long id, @Valid CollegeCompanyVerifyPostRequest collegeCompanyVerifyPostRequest) {

        Long userId = userService.getCurrentUserId();
        CompanyCollegeVerification companyCollegeVerification = companyCollegeVerificationRepo.findByTpoUserIdAndCompanyId(
                userId, id
        ).orElseThrow(()-> new EntityNotFoundException("company verification not found"));

        companyCollegeVerification.setStatus(collegeCompanyVerifyPostRequest.status());
        companyCollegeVerification.setText(collegeCompanyVerifyPostRequest.text());
        companyCollegeVerification.setVerifiedByUser(userRepo.getReferenceById(userId));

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
                                        CompanyResponse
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
