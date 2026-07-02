package com.mukesh.internSetuBe.modules.teacher.controller;


import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutRequest;
import com.mukesh.internSetuBe.modules.teacher.dto.response.TeacherApplicationGetResponse;
import com.mukesh.internSetuBe.modules.teacher.dto.response.TeacherDashboardResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.TeacherInternshipGetResponse;
import com.mukesh.internSetuBe.modules.teacher.service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teacher")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/dashboard")
    public ResponseEntity<TeacherDashboardResponse> getDashboard() {
        return ResponseEntity.status(HttpStatus.OK).body(teacherService.getDashboardSummary());
    }

    @PutMapping("/profile/identity")
    public String updateIdentity(@Valid @RequestBody TeacherIdentityPutRequest teacherIdentityPutRequest) {
        teacherService.updateIdentity(teacherIdentityPutRequest);
        return "identity updated";
    }

    @GetMapping("/internship")
    public ResponseEntity<List<TeacherInternshipGetResponse>> getAllInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(teacherService.getAllInternships());
    }

    @GetMapping("/application")
    public ResponseEntity<List<TeacherApplicationGetResponse>> getAllApplications() {
        return ResponseEntity.status(HttpStatus.OK).body(teacherService.getAllApplications());
    }

    @PutMapping("/application/{id}/approve")
    public ResponseEntity<TeacherApplicationGetResponse> approveApplication(@PathVariable("id") Long id, @RequestParam(required = false, value = "reviewNote") String reviewNote) {
        return ResponseEntity.ok(teacherService.approveApplication(id, reviewNote));
    }

    @PutMapping("/application/{id}/disapprove")
    public ResponseEntity<TeacherApplicationGetResponse> disapproveApplication(@PathVariable("id") Long id, @RequestParam(required = false, value = "reviewNote") String reviewNote) {
        return ResponseEntity.ok(teacherService.disapproveApplication(id, reviewNote));
    }
}
