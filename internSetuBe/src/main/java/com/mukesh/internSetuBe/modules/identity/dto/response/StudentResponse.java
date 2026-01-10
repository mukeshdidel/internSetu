package com.mukesh.internSetuBe.modules.identity.dto.response;

import com.mukesh.internSetuBe.modules.student.dto.response.CertificateDto;
import com.mukesh.internSetuBe.modules.student.dto.response.ProjectDto;
import com.mukesh.internSetuBe.modules.student.dto.response.SkillDto;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentSocialLinksDto;

import java.time.LocalDate;
import java.util.List;

public record StudentResponse(
        Long id,
        String prn,
        String phoneNumber,
        String gender,
        LocalDate dateOfBirth,
        String graduationYear,
        String course,
        String branch,
        String panel,
        String about,
        String resumeLink,
        List<SkillDto> skills,
        List<ProjectDto> projects,
        List<CertificateDto> certificates,
        List<StudentSocialLinksDto> socials
) implements UserProfile {}
