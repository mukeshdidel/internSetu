package com.mukesh.internSetuBe.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PlacementCell {

    @Id
    private Long pcId;

    @Column(unique = true)
    private String instituteName;

    @OneToOne
    @MapsId
    @JoinColumn(name = "pc_id")
    private User user;
}
