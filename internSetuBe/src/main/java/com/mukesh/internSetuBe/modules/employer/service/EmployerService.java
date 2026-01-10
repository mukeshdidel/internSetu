package com.mukesh.internSetuBe.modules.employer.service;


import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.employer.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.modules.employer.mapper.EmployerMapper;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyRepo;
import com.mukesh.internSetuBe.modules.placementCell.dto.response.CollegeResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegesGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.placementCell.entity.CollegeRepo;
import com.mukesh.internSetuBe.modules.employer.repo.InternshipPostingRepo;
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
    private final CompanyRepo companyRepo;
    private final CompanyCollegeVerificationRepo companyCollegeVerificationRepo;


    private final EmployerMapper employerMapper;
    private final InternshipMapper internshipMapper;


    public List<EmployerCollegesGetResponse> getColleges() {
        Long userId =  userService.getCurrentUserId();
        List<CompanyCollegeVerification> companyCollegeVerifications = companyCollegeVerificationRepo.findByEmployerUserId(userId);
        return employerMapper.toEmployerCollegeGetResponseList(companyCollegeVerifications);
    }

    public void postInternship(EmployerInternshipPostRequest employerInternshipPostRequest) {
        Long userId = userService.getCurrentUserId();
        if(!collegeRepo.existsById(employerInternshipPostRequest.collegeId())) {
            throw new EntityNotFoundException("college not found");
        }
        Long companyId = companyRepo.findIdByUserId(userId).orElseThrow(()-> new EntityNotFoundException("company not found"));

        internshipPostingRepo.save(
                internshipMapper.toInternshipPosting(
                        employerInternshipPostRequest,
                        collegeRepo.getReferenceById(employerInternshipPostRequest.collegeId()),
                        companyRepo.getReferenceById(companyId)
                )
        );

    }

    public List<EmployerInternshipGetResponse> getInternships() {
        Long userId = userService.getCurrentUserId();
        List<InternshipPosting> internshipPostings = internshipPostingRepo.findByEmployerUserId(userId);
        return internshipMapper.toEmployerInternshipGetResponseList(internshipPostings);
    }
}
