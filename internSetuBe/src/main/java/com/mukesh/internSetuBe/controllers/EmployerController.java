package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.response.HrCollegesGetReqDto;
import com.mukesh.internSetuBe.services.EmployerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employer")
@RequiredArgsConstructor
public class EmployerController {


    private final EmployerService employerService;

    @GetMapping("/college")
    public ResponseEntity<List<HrCollegesGetReqDto>> getColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getColleges());
    }
}
