package com.mukesh.internSetuBe.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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

    // social media links

    // skills

}
