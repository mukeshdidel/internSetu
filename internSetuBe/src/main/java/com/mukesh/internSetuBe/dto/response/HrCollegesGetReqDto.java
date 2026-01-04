package com.mukesh.internSetuBe.dto.response;


import com.mukesh.internSetuBe.enums.CompanyCollegeVerificationStatus;
import com.mukesh.internSetuBe.models.User;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Builder
public class HrCollegesGetReqDto {
    private Long id;

    private String name;

    private String address;

    private String website;

    private String emailDomain;

    private String docs;

    private CompanyCollegeVerificationStatus status;

    private String text;
}
