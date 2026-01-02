package com.mukesh.internSetuBe.models;


import com.mukesh.internSetuBe.enums.IntershipLocationType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Builder
@RequiredArgsConstructor
@NoArgsConstructor
public class IntershipPosting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @Column(nullable = false, name = "college_id")
    private College college;

    private String title;

    private String description;

    private Double salary;

    private IntershipLocationType location;

    private String duratoin
}
