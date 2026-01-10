package com.mukesh.internSetuBe.modules.employer.controller;


import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegesGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerInternshipGetResponse;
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
    public ResponseEntity<List<EmployerCollegesGetResponse>> getColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getColleges());
    }

    @PostMapping("/internship")
    public String postInternship(@Valid @RequestBody EmployerInternshipPostRequest employerInternshipPostRequest) {
        employerService.postInternship(employerInternshipPostRequest);
        return "posted";
    }

    @GetMapping("/internship")
    public ResponseEntity<List<EmployerInternshipGetResponse>> getInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getInternships());
    }


}
