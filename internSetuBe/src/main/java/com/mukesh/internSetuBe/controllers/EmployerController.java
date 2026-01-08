package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.EmployerInternshipPostReqDto;
import com.mukesh.internSetuBe.dto.response.EmployerCollegesGetResDto;
import com.mukesh.internSetuBe.dto.response.EmployerInternshipGetResDto;
import com.mukesh.internSetuBe.services.EmployerService;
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
    public ResponseEntity<List<EmployerCollegesGetResDto>> getColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getColleges());
    }

    @PostMapping("/internship")
    public String postInternship(@Valid @RequestBody EmployerInternshipPostReqDto employerInternshipPostReqDto) {
        employerService.postInternship(employerInternshipPostReqDto);
        return "posted";
    }

    @GetMapping("/internship")
    public ResponseEntity<List<EmployerInternshipGetResDto>> getInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getInternships());
    }


}
