package com.mukesh.internSetuBe.modules.student.service;


import com.mukesh.internSetuBe.modules.student.dto.response.SocialMediaPlatformDto;
import com.mukesh.internSetuBe.modules.student.entity.SocialMediaPlatform;
import com.mukesh.internSetuBe.modules.student.entity.SocialMediaPlatformRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocialMediaService {

    private final SocialMediaPlatformRepo socialMediaPlatformRepo;

    public List<SocialMediaPlatformDto> getSocialMedia() {
        List<SocialMediaPlatform> socials = socialMediaPlatformRepo.findAll();

        return socials.stream().map(socialMediaPlatform -> SocialMediaPlatformDto
                .builder()
                .id(socialMediaPlatform.getId())
                .name(socialMediaPlatform.getName())
                .iconUrl(socialMediaPlatform.getIconUrl())
                .build()
        ).toList();
    }

}
