package com.mukesh.internSetuBe.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentSocialLinksDto {
    private Long id;
    private SocialMediaPlatformDto socialMediaPlatform;
    private String link;
}
