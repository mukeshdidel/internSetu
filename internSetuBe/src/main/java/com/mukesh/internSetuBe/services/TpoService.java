package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.CollegeCompanyVerifyPostReqDto;
import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.dto.response.TpoCompanyGetReqDto;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.repository.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.repository.CompanyRepo;
import com.mukesh.internSetuBe.repository.PlacementCellRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TpoService {

    private final UserService userService;
    private final PlacementCellRepo placementCellRepo;
    private final CompanyCollegeVerificationRepo companyCollegeVerificationRepo;
    private final CompanyRepo companyRepo;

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

    public void verifyCompany(Long id, @Valid CollegeCompanyVerifyPostReqDto collegeCompanyVerifyPostReqDto) {
        User user = userService.getCurrentUser(User.class);
        CompanyCollegeVerification companyCollegeVerification = companyCollegeVerificationRepo.findByCollegeAndCompany(
                user.getPlacementCellProfile().getCollege(),
                companyRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("entity not found"))
        ).orElseThrow(()-> new EntityNotFoundException("entity not found"));

        companyCollegeVerification.setStatus(collegeCompanyVerifyPostReqDto.getStatus());
        companyCollegeVerification.setText(collegeCompanyVerifyPostReqDto.getText());
        companyCollegeVerification.setVerifiedByUser(user);

        companyCollegeVerificationRepo.save(companyCollegeVerification);

        return;
    }
}
