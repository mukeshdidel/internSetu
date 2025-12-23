package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.response.*;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.projection.UserProjection;
import com.mukesh.internSetuBe.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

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

    public MeDto getProfile() {
        UserProjection user = getCurrentUser(UserProjection.class);
        return MeDto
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


            case STUDENT -> StudentDto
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
                            .name(project.getDescription())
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
            default -> null;
        };
    }
}
