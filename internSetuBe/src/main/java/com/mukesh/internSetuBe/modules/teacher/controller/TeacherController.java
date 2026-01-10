package com.mukesh.internSetuBe.modules.teacher.controller;


import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutRequest;
import com.mukesh.internSetuBe.modules.teacher.service.TeacherService;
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
    public String updateIdentity(@Valid @RequestBody TeacherIdentityPutRequest teacherIdentityPutRequest) {
        teacherService.updateIdentity(teacherIdentityPutRequest);
        return "identity updated";
    }
}
