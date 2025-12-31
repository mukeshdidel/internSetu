package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.services.TpoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tpo")
@RequiredArgsConstructor
public class TpoController {

    private final TpoService tpoService;

    @PutMapping("/profile/identity")
    public String updateIdentity(@Valid @RequestBody TpoIdentityPutReqDto tpoIdentityPutReqDto) {
        tpoService.updateIdentity(tpoIdentityPutReqDto);
        return "identity updated";
    }
}
