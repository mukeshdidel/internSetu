package com.mukesh.internSetuBe.dto.request;


import com.mukesh.internSetuBe.models.Skill;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
public class StudentProfileUpdateReqDto {
    @NotBlank(message = "prn is required")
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

}
