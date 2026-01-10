package com.mukesh.internSetuBe.modules.student.service;


import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.employer.repo.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.student.dto.request.CertificatePostRequest;
import com.mukesh.internSetuBe.modules.student.dto.request.ProjectPostRequest;
import com.mukesh.internSetuBe.dto.request.StudentIdentityUpdateReqDto;
import com.mukesh.internSetuBe.modules.student.dto.response.CertificatePostResDto;
import com.mukesh.internSetuBe.modules.employer.dto.response.CompanyResponse;
import com.mukesh.internSetuBe.modules.student.dto.response.ProjectPostResDto;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentInternshipGetResDto;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.student.entity.*;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final UserService userService;
    private final StudentRepo studentRepo;
    private final SkillRepo skillRepo;
    private final StudentSkillRepo studentSkillRepo;
    private final StudentSocialLinksRepo studentSocialLinksRepo;
    private final SocialMediaPlatformRepo socialMediaPlatformRepo;
    private final ProjectRepo projectRepo;
    private final CertificateRepo certificateRepo;
    private final InternshipPostingRepo internshipPostingRepo;

    public void updateProfileIdentity(StudentIdentityUpdateReqDto studentIdentityUpdateReqDto){

        UserOnlyProjection user = userService.getCurrentUser(UserOnlyProjection.class);

        Student student = studentRepo.findByUserId(user.getId()).orElseThrow(() -> new EntityNotFoundException("student not found"));

        student.setPrn(studentIdentityUpdateReqDto.getPrn());
        student.setPhoneNumber(studentIdentityUpdateReqDto.getPhoneNumber());
        student.setGender(studentIdentityUpdateReqDto.getGender());
        student.setDateOfBirth(studentIdentityUpdateReqDto.getDateOfBirth());
        student.setGraduationYear(studentIdentityUpdateReqDto.getGraduationYear());
        student.setCourse(studentIdentityUpdateReqDto.getCourse());
        student.setBranch(studentIdentityUpdateReqDto.getBranch());
        student.setPanel(studentIdentityUpdateReqDto.getPanel());
        student.setResumeLink(studentIdentityUpdateReqDto.getResumeLink());
        Student updatedStudent = studentRepo.save(student);
    }
     public void addSkill(Long skillId) {
        User user = userService.getCurrentUser(User.class);
        studentSkillRepo.save(
                StudentSkill
                        .builder()
                        .skill(skillRepo.findById(skillId).orElseThrow(()-> new EntityNotFoundException("skill not found")))
                        .student(user.getStudentProfile())
                        .build()
        );
     }

     public void removeSkill(Long studentSkillId) {
         User user = userService.getCurrentUser(User.class);
         Optional<StudentSkill> studentSkill = studentSkillRepo.findById(studentSkillId);
         if(studentSkill.isEmpty()) {
            return;
         }

         if(!Objects.equals(studentSkill.get().getStudent().getId(), user.getStudentProfile().getId())) {
             return;
         }

         studentSkillRepo.deleteById(studentSkillId);
     }

     public void addSocial(Long id, String link) {
        User user = userService.getCurrentUser(User.class);
        studentSocialLinksRepo.save(
                StudentSocialLinks
                        .builder()
                        .socialMediaPlatform(socialMediaPlatformRepo.findById(id).orElseThrow(()-> new EntityNotFoundException("social media not found")))
                        .student(user.getStudentProfile())
                        .link(link)
                        .build()
        );
     }

     public void removeSocial(Long id) {
        User user = userService.getCurrentUser(User.class);
        studentSocialLinksRepo.deleteByIdAndStudent(id, user.getStudentProfile());
        return;
     }

    public void updateSocial(Long id, String link) {
        User user = userService.getCurrentUser(User.class);
        StudentSocialLinks studentSocialLink =  studentSocialLinksRepo.findByIdAndStudent(id, user.getStudentProfile()).orElseThrow(()-> new EntityNotFoundException("cant find link"));
        studentSocialLink.setLink(link);
        return;
    }

    public void updateAbout(String about) {
        User user = userService.getCurrentUser(User.class);
        Student student = user.getStudentProfile();
        student.setAbout(about);
        studentRepo.save(student);
        return;
    }

    public ProjectPostResDto addProject(@Valid ProjectPostRequest projectPostRequest) {
        User user = userService.getCurrentUser(User.class);
        Project project = projectRepo.save(
                Project.builder()
                        .student(user.getStudentProfile())
                        .name(projectPostRequest.getName())
                        .description(projectPostRequest.getDescription())
                        .build()
        );
        return ProjectPostResDto
                .builder()
                .id(project.getId())
                .description(project.getDescription())
                .name(project.getName())
                .build();
    }

    @Transactional
    public void deleteProject(Long id) {
        User user = userService.getCurrentUser(User.class);
        projectRepo.deleteByIdAndStudent(id, user.getStudentProfile());
    }

    public CertificatePostResDto addCertificate(@Valid CertificatePostRequest certificatePostReqDto) {
        User user = userService.getCurrentUser(User.class);
        Certificate certificate = certificateRepo.save(
                Certificate.builder()
                        .issuedBy(certificatePostReqDto.getIssuedBy())
                        .issuedDate(certificatePostReqDto.getIssuedDate())
                        .name(certificatePostReqDto.getName())
                        .student(user.getStudentProfile())
                        .url(certificatePostReqDto.getUrl())
                        .build()
        );
        return CertificatePostResDto
                .builder()
                .id(certificate.getId())
                .name(certificate.getName())
                .issuedBy(certificate.getIssuedBy())
                .issuedDate(certificate.getIssuedDate())
                .url(certificate.getUrl())
                .build();
    }

    @Transactional
    public void deleteCertificate(Long id){
        User user = userService.getCurrentUser(User.class);
        certificateRepo.deleteByIdAndStudent(id, user.getStudentProfile());
        return;
    }

    public List<StudentInternshipGetResDto> getInternships() {
        User user = userService.getCurrentUser(User.class);

        List<InternshipPosting> internshipPostings = internshipPostingRepo.findByCollegeAndStatus(user.getStudentProfile().getCollege(), InternshipStatus.LIVE);

        return internshipPostings.stream().map(
                internship -> StudentInternshipGetResDto
                        .builder()
                        .id(internship.getId())
                        .title(internship.getTitle())
                        .description(internship.getDescription())
                        .salary(internship.getSalary())
                        .location(internship.getLocation())
                        .duration(internship.getDuration())
                        .startDate(internship.getStartDate())
                        .deadline(internship.getDeadline())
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
}
