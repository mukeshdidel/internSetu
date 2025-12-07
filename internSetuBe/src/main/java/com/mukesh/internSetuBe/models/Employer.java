package com.mukesh.internSetuBe.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Employer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String websiteUrl;

    private String location;

    private String description;

    // --- VERIFICATION ---
    // Corporate Identity Number (Standard in India for Pvt Ltd companies)
    // Helps TPO verify the company exists legally.
    @Column(nullable = false)
    private String cinNumber;

    @Column(nullable = false)
    private String contactPersonName;

    @Column(nullable = false)
    private String designation;

    @Column(nullable = false)
    private String contactPhone;

    private String linkedinProfile;

}
