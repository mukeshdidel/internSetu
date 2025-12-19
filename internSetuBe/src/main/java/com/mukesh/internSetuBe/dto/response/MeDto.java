package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MeDto {
    private Long id;
    private String email;
    private String role;
    private Boolean isActive;

    private Object profile;
}