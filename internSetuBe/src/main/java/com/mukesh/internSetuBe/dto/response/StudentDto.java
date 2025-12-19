package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
@Builder
public class StudentDto {
    private Long id;
    private String prn;

    private String phoneNumber;

    private String gender;

    private LocalDate dateOfBirth;

    private String graduationYear;

    private String course;

    private String branch;

    private String panel;

    private String about;

    private String resumeLink;

    private List<SkillDto> skills;

    private List<ProjectDto> projects;

    private List<CertificateDto> certificates;

    private List<StudentSocialLinksDto> socials;

}
