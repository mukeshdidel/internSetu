package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeCompanyVerifyPostRequest;
import com.mukesh.internSetuBe.dto.request.TpoIdentityPutReqDto;
import com.mukesh.internSetuBe.dto.response.TpoCompanyGetReqDto;
import com.mukesh.internSetuBe.dto.response.TpoInternshipGetReqDto;
import com.mukesh.internSetuBe.enums.InternshipStatus;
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
    public String verifyCompany(@Valid @RequestBody CollegeCompanyVerifyPostRequest collegeCompanyVerifyPostRequest, @PathVariable Long id) {
        tpoService.verifyCompany(id, collegeCompanyVerifyPostRequest);
        return "verification done";
    }

    @GetMapping("/internship")
    public ResponseEntity<List<TpoInternshipGetReqDto>> getInternships(){
        return ResponseEntity.status(HttpStatus.OK).body(tpoService.getInternships());
    }

    @PostMapping("/internship/{id}/status")
    public String updateInternshipStatus(@RequestParam InternshipStatus status, @PathVariable Long id) {
        tpoService.updateInternshipStatus(id, status);
        return "status updated";
    }
}
