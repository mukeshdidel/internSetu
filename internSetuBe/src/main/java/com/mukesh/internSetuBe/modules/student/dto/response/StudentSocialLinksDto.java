package com.mukesh.internSetuBe.modules.student.dto.response;

public record StudentSocialLinksDto(
        Long id,
        SocialMediaPlatformDto socialMediaPlatform,
        String link
) {}
