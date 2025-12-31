package com.mukesh.internSetuBe.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CertificatePostReqDto {
    @NotBlank(message = "name is required")
    private String name;

    private LocalDate issuedDate;

    private String issuedBy;
    @NotBlank(message = "url is required")
    private String url;

}
