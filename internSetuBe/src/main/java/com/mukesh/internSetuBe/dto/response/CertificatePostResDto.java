package com.mukesh.internSetuBe.dto.response;

import java.time.LocalDate;

public record CertificatePostResDto(
        Long id,
        String name,
        LocalDate issuedDate,
        String issuedBy,
        String url
) {}
