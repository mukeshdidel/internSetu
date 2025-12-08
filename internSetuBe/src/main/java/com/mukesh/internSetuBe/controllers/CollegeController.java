package com.mukesh.internSetuBe.controllers;

import com.mukesh.internSetuBe.dto.request.CollegeRegisterReqDto;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.services.CollegeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CollegeController {

    private final CollegeService collegeService;

    @PostMapping("/register-college")
    public ResponseEntity<College> registerCollege(@Valid @RequestBody CollegeRegisterReqDto collegeRegisterReqDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(collegeService.createCollege(collegeRegisterReqDto));
    }


}
