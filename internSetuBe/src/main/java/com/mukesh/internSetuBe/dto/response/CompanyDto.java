package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.IndustryType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Builder
public class CompanyDto {

    private Long id;

    private String name;

    private String websiteUrl;
    private String location;

    private String description;

    private IndustryType industryType;

    private Boolean isVerified;

    private String hrEmail;

    private String linkedinProfile;

}
