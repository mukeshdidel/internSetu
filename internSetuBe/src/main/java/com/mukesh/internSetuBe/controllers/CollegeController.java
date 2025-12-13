package com.mukesh.internSetuBe.controllers;

import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.projection.CollegeOnlyProjection;
import com.mukesh.internSetuBe.services.CollegeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CollegeController {
    private final CollegeService collegeService;

    @GetMapping("/public/college")
    public ResponseEntity<List<CollegeOnlyProjection>> getAllColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(collegeService.retrieveAllColleges());
    }

}
