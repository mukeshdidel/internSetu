package com.mukesh.internSetuBe.dto.response;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class CertificateDto {
    private Long id;

    private String name;

    private String issuedBy;

    private LocalDate issuedDate;

    private String url;
}
