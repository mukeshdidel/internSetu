package com.mukesh.internSetuBe.modules.employer.service;


import com.mukesh.internSetuBe.modules.employer.dto.request.CompanyCollegeVerificationPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegesGetResponse;
import com.mukesh.internSetuBe.modules.employer.mapper.CompanyCollegeVerificationMapper;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.placementCell.entity.CollegeRepo;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyRepo;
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

    private final CompanyCollegeVerificationMapper companyCollegeVerificationMapper;

    public EmployerCollegesGetResponse verificationRequestToCollege(CompanyCollegeVerificationPostRequest companyCollegeVerificationPostRequest) {
        Long userId = userService.getCurrentUserId();

        Long companyId = companyRepo.findIdByUserId(userId).orElseThrow(()-> new EntityNotFoundException("company not found"));
        College college = collegeRepo.findById(companyCollegeVerificationPostRequest.collegeId()).orElseThrow(()-> new EntityNotFoundException("college not found"));

        CompanyCollegeVerification companyCollegeVerification = companyCollegeVerificationMapper.toEntity(companyCollegeVerificationPostRequest, college, companyRepo.getReferenceById(companyId));
        companyCollegeVerificationRepo.save(companyCollegeVerification);

        return companyCollegeVerificationMapper.toEmployerCollegesGetResponse(companyCollegeVerification);

    }
}
