package com.mukesh.internSetuBe.modules.employer.controller;


import com.mukesh.internSetuBe.modules.internship.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerApplicationGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegeGetResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.service.EmployerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employer")
@RequiredArgsConstructor
public class EmployerController {


    private final EmployerService employerService;

    @GetMapping("/college")
    public ResponseEntity<List<EmployerCollegeGetResponse>> getColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getColleges());
    }

    @PostMapping("/internship")
    public ResponseEntity<EmployerInternshipGetResponse> postInternship(@Valid @RequestBody EmployerInternshipPostRequest employerInternshipPostRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.postInternship(employerInternshipPostRequest));
    }

    @GetMapping("/internship")
    public ResponseEntity<List<EmployerInternshipGetResponse>> getInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getInternships());
    }

    @GetMapping("/applications")
    public ResponseEntity<List<EmployerApplicationGetResponse>> getApplications() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getApplications());
    }


}
