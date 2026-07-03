package com.mukesh.internSetuBe.modules.student.service;


import com.mukesh.internSetuBe.enums.NotificationType;
import com.mukesh.internSetuBe.modules.application.dto.response.StudentApplicationGetResponse;
import com.mukesh.internSetuBe.modules.application.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.application.enums.ApplicationStatus;
import com.mukesh.internSetuBe.modules.application.repo.InternshipApplicationRepo;
import com.mukesh.internSetuBe.modules.internship.dto.response.StudentInternshipGetResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.StudentInternshipWithStatus;
import com.mukesh.internSetuBe.modules.internship.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import com.mukesh.internSetuBe.modules.interview.enums.ScheduleStatus;
import com.mukesh.internSetuBe.modules.interview.repo.InterviewScheduleRepo;
import com.mukesh.internSetuBe.modules.employer.repo.CompanyRepo;
import com.mukesh.internSetuBe.modules.employer.repo.EmployerRepo;
import com.mukesh.internSetuBe.modules.student.dto.request.CertificatePostRequest;
import com.mukesh.internSetuBe.modules.application.dto.request.InternshipApplyPostRequest;
import com.mukesh.internSetuBe.modules.student.dto.request.ProjectPostRequest;
import com.mukesh.internSetuBe.modules.student.dto.request.StudentIdentityUpdateRequest;
import com.mukesh.internSetuBe.modules.student.dto.response.*;
import com.mukesh.internSetuBe.modules.internship.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.notification.service.NotificationService;
import com.mukesh.internSetuBe.modules.student.entity.*;
import com.mukesh.internSetuBe.modules.student.mapper.StudentMapper;
import com.mukesh.internSetuBe.modules.student.repo.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    // services
    private final UserService userService;

    // repos
    private final StudentRepo studentRepo;
    private final SkillRepo skillRepo;
    private final StudentSkillRepo studentSkillRepo;
    private final StudentSocialLinksRepo studentSocialLinksRepo;
    private final SocialMediaPlatformRepo socialMediaPlatformRepo;
    private final ProjectRepo projectRepo;
    private final CertificateRepo certificateRepo;
    private final InternshipPostingRepo internshipPostingRepo;
    private final InternshipApplicationRepo internshipApplicationRepo;
    private final InterviewScheduleRepo interviewScheduleRepo;
    private final EmployerRepo employerRepo;
    private final CompanyRepo companyRepo;
    private final NotificationService notificationService;

    // mappers
    private final StudentMapper studentMapper;
    private final InternshipMapper internshipMapper;

    public StudentDashboardResponse getDashboardSummary() {
        Long userId = userService.getCurrentUserId();

        List<StudentInternshipWithStatus> availableInternships = internshipPostingRepo.findByStudentUserIdAndStatus(userId, InternshipStatus.LIVE);
        List<InternshipApplication> applications = internshipApplicationRepo.findByStudentUserId(userId);
        List<InterviewSchedule> interviews = interviewScheduleRepo.findByStudentUserId(userId);

        long shortlistedApplications = applications.stream().filter(a -> a.getStatus() == ApplicationStatus.SHORTLISTED).count();
        long interviewingApplications = applications.stream().filter(a -> a.getStatus() == ApplicationStatus.INTERVIEWING).count();
        long selectedApplications = applications.stream().filter(a -> a.getStatus() == ApplicationStatus.SELECTED).count();
        long rejectedApplications = applications.stream().filter(a -> a.getStatus() == ApplicationStatus.REJECTED).count();
        long upcomingInterviews = interviews.stream().filter(i -> i.getScheduleStatus() == ScheduleStatus.SCHEDULED).count();

        return new StudentDashboardResponse(
                availableInternships.size(),
                applications.size(),
                shortlistedApplications,
                interviewingApplications,
                selectedApplications,
                rejectedApplications,
                upcomingInterviews
        );
    }

    public void updateProfileIdentity(StudentIdentityUpdateRequest studentIdentityUpdateRequest){

        Long userId = userService.getCurrentUserId();
        Student student = studentRepo.findById(userId).orElseThrow(() -> new EntityNotFoundException("student not found"));

        studentMapper.updateStudentFromStudentIdentityUpdateRequest(studentIdentityUpdateRequest, student);
        studentRepo.save(student);

    }
     public void addSkill(Long skillId) {
        Long userId = userService.getCurrentUserId();

        if(!skillRepo.existsById(skillId)) {
            throw new EntityNotFoundException("skill not found");
        }

        studentSkillRepo.save(
                studentMapper.toStudentSkillEntity(
                        skillRepo.getReferenceById(skillId),
                        studentRepo.getReferenceById(userId)
                )
        );

     }

     public void removeSkill(Long studentSkillId) {
         Long userId = userService.getCurrentUserId();
         studentSkillRepo.deleteByIdAndStudent(studentSkillId, studentRepo.getReferenceById(userId));
     }

     public StudentSocialLinksResponse addSocial(Long id, String link) {
        Long userId = userService.getCurrentUserId();

        SocialMediaPlatform socialMediaPlatform = socialMediaPlatformRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Social Media Platform not found"));

         StudentSocialLink studentSocialLink = studentSocialLinksRepo.save(
            studentMapper.toStudentSocialLinkEntity(
                    studentRepo.getReferenceById(userId),
                    socialMediaPlatform,
                    link
            )
        );

        return studentMapper.toSocialResponse(studentSocialLink);
     }


     public void removeSocial(Long id) {
        Long userId = userService.getCurrentUserId();
        studentSocialLinksRepo.deleteByIdAndStudent(id, studentRepo.getReferenceById(userId));
     }

    public void updateSocial(Long id, String link) {
        Long userId = userService.getCurrentUserId();
        StudentSocialLink studentSocialLink =  studentSocialLinksRepo.findByIdAndStudent(id, studentRepo.getReferenceById(userId))
                .orElseThrow(()-> new EntityNotFoundException("cant find link"));

        studentSocialLink.setLink(link);
        studentSocialLinksRepo.save(studentSocialLink);
    }

    public void updateAbout(String about) {
        Long userId = userService.getCurrentUserId();
        studentRepo.updateAboutById(about, userId);
    }

    public ProjectResponse addProject(@Valid ProjectPostRequest projectPostRequest) {
        Long userId = userService.getCurrentUserId();
        return studentMapper.toProjectResponse(
                projectRepo.save(
                        studentMapper.toProjectEntity(
                                projectPostRequest,
                                studentRepo.getReferenceById(userId)
                        )
                )
        );
    }

    @Transactional
    public void deleteProject(Long id) {
        Long userId = userService.getCurrentUserId();
        projectRepo.deleteByIdAndStudent(id, studentRepo.getReferenceById(userId));
    }

    public CertificateResponse addCertificate(@Valid CertificatePostRequest certificatePostRequest) {
        Long userId = userService.getCurrentUserId();

        Certificate certificate = certificateRepo.save(
                studentMapper.toCertificateEntity(
                        certificatePostRequest,
                        studentRepo.getReferenceById(userId)
                )
        );
        return studentMapper.toCertificateResponse(certificate);
    }

    @Transactional
    public void deleteCertificate(Long id){
        Long userId = userService.getCurrentUserId();
        certificateRepo.deleteByIdAndStudent(id, studentRepo.getReferenceById(userId));
    }

    public List<StudentInternshipGetResponse> getInternships() {
        Long userId = userService.getCurrentUserId();
        List<StudentInternshipWithStatus> internshipWithStatuses = internshipPostingRepo.findByStudentUserIdAndStatus(userId, InternshipStatus.LIVE);

        return internshipMapper.toStudentInternshipGetResponseList(internshipWithStatuses);
    }

    public void applyForInternship(InternshipApplyPostRequest internshipApplyPostRequest) {
        Long userId = userService.getCurrentUserId();

        InternshipPosting internshipPosting = internshipPostingRepo.findById(internshipApplyPostRequest.internshipId())
                .orElseThrow(() -> new EntityNotFoundException("Internship posting not found"));

        if(internshipApplicationRepo.existsByInternshipPostingAndStudent(
                internshipPosting,
                studentRepo.getReferenceById(userId)
        )) {
            throw new IllegalStateException("You have already applied for this internship");
        }

        InternshipApplication internshipApplication = studentMapper.toInternshipApplication(
                internshipApplyPostRequest,
                internshipPosting,
                studentRepo.getReferenceById(userId)
        );
        internshipApplicationRepo.save(internshipApplication);

        companyRepo.findById(internshipPosting.getCompany().getId())
            .ifPresent(company -> employerRepo.findByCompanyId(company.getId()).forEach(employer ->
                notificationService.createNotification(
                    employer.getUser(),
                    "New application received",
                    "A student applied for " + internshipPosting.getTitle(),
                    NotificationType.APPLICATION_SUBMITTED,
                    "/recruiter/applications"
                )
            ));
    }

    public List<StudentApplicationGetResponse> getApplications() {
        Long userId = userService.getCurrentUserId();
        List<InternshipApplication> internshipApplications = internshipApplicationRepo.findByStudentUserId(userId);
        return internshipMapper.toStudentApplicationGetResponseList(internshipApplications);

    }


    @Transactional
    public StudentApplicationGetResponse updateApplication(Long id, InternshipApplyPostRequest internshipApplyPostRequest) {
        Long userId = userService.getCurrentUserId();
        InternshipApplication internshipApplication = internshipApplicationRepo.findByIdAndStudent(id, studentRepo.getReferenceById(userId))
                .orElseThrow(() -> new EntityNotFoundException("Internship application not found"));
        studentMapper.updateInternshipApplication(internshipApplication, internshipApplyPostRequest);
        return internshipMapper.toStudentApplicationGetResponse(internshipApplication);
    }

}
