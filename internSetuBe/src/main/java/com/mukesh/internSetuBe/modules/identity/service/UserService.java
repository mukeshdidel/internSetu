package com.mukesh.internSetuBe.modules.identity.service;


import com.mukesh.internSetuBe.dto.response.*;
import com.mukesh.internSetuBe.modules.identity.dto.response.*;
import com.mukesh.internSetuBe.modules.student.dto.response.*;
import com.mukesh.internSetuBe.projection.UserProjection;
import com.mukesh.internSetuBe.modules.identity.entity.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public boolean isActivated(String email) {
        return userRepo.findIsActiveByEmail(email);
    }

    public <T> T getCurrentUser(Class<T> type) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return userRepo.findByEmail(authentication.getName(), type).orElseThrow(()-> new UsernameNotFoundException("user with email not found"));
    }

    public MeResponse getProfile() {
        UserProjection user = getCurrentUser(UserProjection.class);
        return MeResponse
                .builder()
                .id(user.getId())
                .email(user.getEmail())
                .isActive(user.getIsActive())
                .role(user.getRole().name())
                .profile(mapProfile(user))
                .build();
    }

    private Object mapProfile(UserProjection user) {
        return switch (user.getRole()) {

            case STUDENT -> StudentResponse
                    .builder()
                    .id(user.getStudentProfile().getId())
                    .prn(user.getStudentProfile().getPrn())
                    .phoneNumber(user.getStudentProfile().getPhoneNumber())
                    .gender(user.getStudentProfile().getGender())
                    .dateOfBirth(user.getStudentProfile().getDateOfBirth())
                    .graduationYear(user.getStudentProfile().getGraduationYear())
                    .course(user.getStudentProfile().getCourse())
                    .branch(user.getStudentProfile().getBranch())
                    .panel(user.getStudentProfile().getPanel())
                    .about(user.getStudentProfile().getAbout())
                    .resumeLink(user.getStudentProfile().getResumeLink())
                    .skills(user.getStudentProfile().getSkills().stream().map(studentSkill -> SkillDto
                            .builder()
                            .id(studentSkill.getSkill().getId())
                            .name(studentSkill.getSkill().getName())
                            .build()

                    ).toList())
                    .projects(user.getStudentProfile().getProjects().stream().map(project -> ProjectDto
                            .builder()
                            .id(project.getId())
                            .name(project.getName())
                            .description(project.getDescription())
                            .build()
                    ).toList())
                    .certificates(user.getStudentProfile().getCertificates().stream().map(certificate -> CertificateDto
                            .builder()
                            .id(certificate.getId())
                            .name(certificate.getName())
                            .issuedBy(certificate.getIssuedBy())
                            .issuedDate(certificate.getIssuedDate())
                            .url(certificate.getUrl())
                            .build()
                    ).toList())
                    .socials(user.getStudentProfile().getStudentSocialLinks().stream().map(studentSocialLinks -> StudentSocialLinksDto
                            .builder()
                            .id(studentSocialLinks.getId())
                            .socialMediaPlatform(SocialMediaPlatformDto
                                    .builder()
                                    .id(studentSocialLinks.getSocialMediaPlatform().getId())
                                    .name(studentSocialLinks.getSocialMediaPlatform().getName())
                                    .iconUrl(studentSocialLinks.getSocialMediaPlatform().getIconUrl())
                                    .build()
                            )
                            .build()
                    ).toList())
                    .build();

            case COLLEGE_ADMIN, TPO -> TpoResponse
                    .builder()
                    .id(user.getPlacementCellProfile().getId())
                    .employeeId(user.getPlacementCellProfile().getEmployeeId())
                    .designation(user.getPlacementCellProfile().getDesignation())
                    .phoneNumber(user.getPlacementCellProfile().getPhoneNumber())
                    .cabinLocation(user.getPlacementCellProfile().getCabinLocation())
                    .build();

            case TEACHER -> TeacherResponse
                    .builder()
                    .id(user.getTeacherProfile().getId())
                    .employeeId(user.getTeacherProfile().getEmployeeId())
                    .designation(user.getTeacherProfile().getDesignation())
                    .department(user.getTeacherProfile().getDepartment())
                    .specialization(user.getTeacherProfile().getSpecialization())
                    .phoneNumber(user.getTeacherProfile().getPhoneNumber())
                    .cabinLocation(user.getTeacherProfile().getCabinLocation())
                    .build();

            case HR, RECRUITER -> EmployerResponse
                    .builder()
                    .id(user.getEmployerProfile().getId())
                    .linkedinProfile(user.getEmployerProfile().getLinkedinProfile())
                    .build();

            default -> null;
        };
    }
}
