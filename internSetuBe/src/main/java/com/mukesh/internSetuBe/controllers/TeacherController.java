package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.TeacherIdentityPutReqDto;
import com.mukesh.internSetuBe.services.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    @PutMapping("/profile/identity")
    public String updateIdentity(@Valid @RequestBody TeacherIdentityPutReqDto teacherIdentityPutReqDto) {
        teacherService.updateIdentity(teacherIdentityPutReqDto);
        return "identity updated";
    }
}
