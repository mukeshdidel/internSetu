package com.mukesh.internSetuBe.modules.student.mapper;


import com.mukesh.internSetuBe.modules.student.dto.response.CertificateDto;
import com.mukesh.internSetuBe.modules.student.entity.Certificate;
import com.mukesh.internSetuBe.modules.identity.dto.response.StudentResponse;
import com.mukesh.internSetuBe.modules.student.dto.response.ProjectDto;
import com.mukesh.internSetuBe.modules.student.dto.response.SkillDto;
import com.mukesh.internSetuBe.modules.student.dto.response.SocialMediaPlatformDto;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentSocialLinksDto;
import com.mukesh.internSetuBe.modules.student.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    // Entity -> dto (Student -> StudentResponse)
    @Mapping(target = "socials", source = "studentSocialLinks")
    StudentResponse toStudentResponse(Student student);


    @Mapping(target = "id", source = "skill.id")
    @Mapping(target = "name", source = "skill.name")
    SkillDto toSkillDto(StudentSkill studentSkill);

    @Mapping(target = "socialMediaPlatform", source = "socialMediaPlatform")
    StudentSocialLinksDto toSocialDto(StudentSocialLinks entity);

    ProjectDto toProjectDto(Project project);

    CertificateDto toCertificateDto(Certificate certificate);

    SocialMediaPlatformDto toPlatformDto(SocialMediaPlatform entity);
}
