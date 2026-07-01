package com.mukesh.internSetuBe.modules.employer.service;


import com.mukesh.internSetuBe.modules.application.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.application.enums.ApplicationStatus;
import com.mukesh.internSetuBe.modules.application.repo.InternshipApplicationRepo;
import com.mukesh.internSetuBe.modules.internship.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerApplicationGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegeGetResponse;
import com.mukesh.internSetuBe.modules.internship.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.employer.enums.CompanyCollegeVerificationStatus;
import com.mukesh.internSetuBe.modules.employer.mapper.CompanyCollegeVerificationMapper;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyCollegeVerificationRepo;
import com.mukesh.internSetuBe.modules.employer.mapper.EmployerMapper;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyRepo;
import com.mukesh.internSetuBe.modules.internship.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import com.mukesh.internSetuBe.modules.placementCell.repo.CollegeRepo;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.student.entity.Skill;
import com.mukesh.internSetuBe.modules.student.repo.SkillRepo;
import com.mukesh.internSetuBe.modules.identity.service.EmailService;
import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerApplicationSendEmailRequest;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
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
    private final SkillRepo skillRepo;
    private final InternshipApplicationRepo internshipApplicationRepo;
    private final EmailService emailService;


    private final EmployerMapper employerMapper;
    private final InternshipMapper internshipMapper;
    private final CompanyCollegeVerificationMapper companyCollegeVerificationMapper;


    public List<EmployerCollegeGetResponse> getColleges() {
        Long userId =  userService.getCurrentUserId();
        List<CompanyCollegeVerification> companyCollegeVerifications = companyCollegeVerificationRepo.findByEmployerUserId(userId);
        return companyCollegeVerificationMapper.toEmployerCollegeGetResponseList(companyCollegeVerifications);
    }

    public EmployerInternshipGetResponse postInternship(EmployerInternshipPostRequest employerInternshipPostRequest) {
        Long userId = userService.getCurrentUserId();

        College college = collegeRepo.findById(employerInternshipPostRequest.collegeId())
                .orElseThrow(() -> new EntityNotFoundException("college not found"));

        Long companyId = companyRepo.findIdByUserId(userId)
                .orElseThrow(()-> new EntityNotFoundException("company not found"));

        List<Skill> requiredSkills = skillRepo.findAllById(employerInternshipPostRequest.requiredSkills());

        InternshipPosting internshipPosting = internshipPostingRepo.save(
                internshipMapper.toInternshipPosting(
                        employerInternshipPostRequest,
                        college,
                        companyRepo.getReferenceById(companyId),
                        requiredSkills
                )
        );
        return internshipMapper.toEmployerInternshipGetResponse(internshipPosting);
    }

    public List<EmployerInternshipGetResponse> getInternships() {
        Long userId = userService.getCurrentUserId();
        List<InternshipPosting> internshipPostings = internshipPostingRepo.findByEmployerUserId(userId);
        return internshipMapper.toEmployerInternshipGetResponseList(internshipPostings);
    }

    public List<EmployerApplicationGetResponse> getApplications() {
        Long userId = userService.getCurrentUserId();
        List<InternshipApplication> applications = internshipApplicationRepo.findByEmployerUserIdAndIsApproved(userId, true);
        return internshipMapper.toEmployerApplicationGetResponseList(applications);

    }


    @Transactional
    public void updateApplicationStatus(Long applicationId, ApplicationStatus status) {
        Long userId = userService.getCurrentUserId();
        InternshipApplication application = internshipApplicationRepo.findByIdAndEmployerUserId(applicationId, userId)
                .orElseThrow(() -> new EntityNotFoundException("Application not found"));
        application.setStatus(status);
        return;
    }

    public void sendEmailToApplicant(Long applicationId, EmployerApplicationSendEmailRequest request) {
        Long userId = userService.getCurrentUserId();

        InternshipApplication application = internshipApplicationRepo.findByIdAndEmployerUserId(applicationId, userId)
                .orElseThrow(() -> new EntityNotFoundException("Application not found"));

        // prefer provided recipientEmail but fallback to student's email if necessary
        String to = request.recipientEmail();
        if(to == null || to.isBlank()){
            to = application.getStudent().getUser().getEmail();
        }

        emailService.sendMail(to, request.subject(), request.message());
    }
}
