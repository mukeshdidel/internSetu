package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.response.HrCollegesGetReqDto;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import com.mukesh.internSetuBe.models.User;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployerService {

    private final UserService userService;


    public List<HrCollegesGetReqDto> getColleges() {
        User user =  userService.getCurrentUser(User.class);

        List<CompanyCollegeVerification> companyCollegeVerifications = user.getEmployerProfile().getCompany().getCompanyCollegeVerifications();

        return companyCollegeVerifications.stream().map(companyCollegeVerification ->
                    HrCollegesGetReqDto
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
}
