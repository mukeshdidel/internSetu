package com.mukesh.internSetuBe.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {
    @Id
    private Long studentId;

    @OneToOne
    @MapKey
    @JoinColumn(name = "student_id")
    private User user;

    private String about;

    @Column(unique = true)
    private String prn;

    private String department;

    private Integer graduationYear;

    private String resumeUrl;

}
