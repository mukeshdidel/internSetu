package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeCompanyVerifyPostReqDto;
import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.dto.response.TpoCompanyGetReqDto;
import com.mukesh.internSetuBe.services.TpoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/company")
    public ResponseEntity<List<TpoCompanyGetReqDto>> getCompanies() {
        return ResponseEntity.status(HttpStatus.OK).body(tpoService.getCompanies());
    }

    @PostMapping("/company/{id}/verify")
    public String verifyCompany(@Valid @RequestBody CollegeCompanyVerifyPostReqDto collegeCompanyVerifyPostReqDto, @PathVariable Long id) {
        tpoService.verifyCompany(id, collegeCompanyVerifyPostReqDto);
        return "verification done";
    }
}
