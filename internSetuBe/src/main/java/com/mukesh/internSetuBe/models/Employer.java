package com.mukesh.internSetuBe.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Employer {
    @Id
    private Long employerId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "employer_id")
    private User user;

    private String companyName;
    private String companyWebsite;
    private String contactNo;
    private String address;
}
