package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CollegeDto {
    private Long id;
    private String name;
    private String address;
    private String website;
    private String emailDomain;

}
