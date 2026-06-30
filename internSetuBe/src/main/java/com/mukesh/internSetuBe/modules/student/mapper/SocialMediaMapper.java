package com.mukesh.internSetuBe.modules.student.mapper;


import com.mukesh.internSetuBe.modules.student.dto.response.SocialMediaPlatformResponse;
import com.mukesh.internSetuBe.modules.student.entity.SocialMediaPlatform;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SocialMediaMapper {

    // entity -> dto (SocialMediaPlatform -> SocialMediaPlatformResponse)
    SocialMediaPlatformResponse toResponse(SocialMediaPlatform socialMediaPlatform);
    List<SocialMediaPlatformResponse> toResponseList(List<SocialMediaPlatform> socialMediaPlatforms);
}
