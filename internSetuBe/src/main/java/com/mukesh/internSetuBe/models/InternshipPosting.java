package com.mukesh.internSetuBe.models;


import com.mukesh.internSetuBe.enums.InternshipStatus;
import com.mukesh.internSetuBe.enums.InternshipLocationType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternshipPosting {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, name = "college_id")
    private College college;

    private String title;

    private String description;

    private Double salary;

    private InternshipLocationType location;

    private String duration;

    private LocalDate startDate;

    private LocalDateTime deadline;

    private InternshipStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
