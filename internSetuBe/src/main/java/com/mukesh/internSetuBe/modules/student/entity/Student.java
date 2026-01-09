package com.mukesh.internSetuBe.modules.student.entity;


import com.mukesh.internSetuBe.models.Certificate;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.models.InternshipApplication;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "college_id", nullable = false)
    private College college;

    @Column(unique = true, nullable = false)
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

//    public boolean addSkill(Skill skill) {
//        if(skill == null || skill.getId() == null) {
//            return false;
//        }
//        return true
//    }
//
//    public void removeSkill(Skill skill){
//        if(skill != null) {
//            skills.remove(skill);
//        }
//    }

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<StudentSkill> skills;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Project> projects;


    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Certificate> certificates;


    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<StudentSocialLinks> studentSocialLinks;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<InternshipApplication> applications;



}
