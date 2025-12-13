package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.StudentProfileUpdateReqDto;
import com.mukesh.internSetuBe.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    
    @PutMapping("/profile")
    public String updateProfile(@Valid @RequestBody StudentProfileUpdateReqDto studentProfileUpdateReqDto){
        studentService.updateProfile(studentProfileUpdateReqDto);
        return "profile updated";
    }


}
