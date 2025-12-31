package com.mukesh.internSetuBe.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CertificatePostResDto {
    private Long id;
    private String name;
    private LocalDate issuedDate;
    private String issuedBy;
    private String url;
}

