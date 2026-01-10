package com.mukesh.internSetuBe.modules.student.service;


import com.mukesh.internSetuBe.modules.student.dto.response.SocialMediaPlatformResponse;
import com.mukesh.internSetuBe.modules.student.entity.SocialMediaPlatform;
import com.mukesh.internSetuBe.modules.student.entity.SocialMediaPlatformRepo;
import com.mukesh.internSetuBe.modules.student.mapper.SocialMediaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocialMediaService {

    private final SocialMediaPlatformRepo socialMediaPlatformRepo;

    private final SocialMediaMapper socialMediaMapper;

    public List<SocialMediaPlatformResponse> getSocialMedia() {

        List<SocialMediaPlatform> socials = socialMediaPlatformRepo.findAll();
        return socialMediaMapper.toResponseList(socials);

    }

}
