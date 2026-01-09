package com.mukesh.internSetuBe.dto.response;

import java.time.LocalDate;

public record CertificateDto(
        Long id,
        String name,
        String issuedBy,
        LocalDate issuedDate,
        String url
) {}
