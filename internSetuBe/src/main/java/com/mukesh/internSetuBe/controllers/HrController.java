package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CompanyCollegeVerificationPostRequest;
import com.mukesh.internSetuBe.dto.response.EmployerCollegesGetResDto;
import com.mukesh.internSetuBe.services.HrService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hr")
@RequiredArgsConstructor
public class HrController {

    private final HrService hrService;

    @PostMapping("/verification-request-to-college")
    public ResponseEntity<EmployerCollegesGetResDto> verificationRequestToCollege(@Valid @RequestBody CompanyCollegeVerificationPostRequest companyCollegeVerificationPostRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hrService.verificationRequestToCollege(companyCollegeVerificationPostRequest));
    }

}
