package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.response.SocialMediaPlatformDto;
import com.mukesh.internSetuBe.services.SocialMediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class PublicController {
    private final SocialMediaService socialMediaService;


    @GetMapping("/social-media")
    public ResponseEntity<List<SocialMediaPlatformDto>> getSocialMedia() {
        return ResponseEntity.ok(socialMediaService.getSocialMedia());
    }
}
