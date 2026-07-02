package com.mukesh.internSetuBe.modules.employer.controller;


import com.mukesh.internSetuBe.modules.application.enums.ApplicationStatus;
import com.mukesh.internSetuBe.modules.interview.dto.request.EmployerInterviewScheduleRequest;
import com.mukesh.internSetuBe.modules.employer.dto.request.EmployerApplicationSendEmailRequest;
import com.mukesh.internSetuBe.modules.internship.dto.request.EmployerInternshipPostRequest;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerApplicationGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerCollegeGetResponse;
import com.mukesh.internSetuBe.modules.employer.dto.response.EmployerDashboardResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.EmployerInternshipGetResponse;
import com.mukesh.internSetuBe.modules.employer.service.EmployerService;
import com.mukesh.internSetuBe.modules.interview.dto.response.EmployerInterviewScheduleResponse;
import com.mukesh.internSetuBe.modules.interview.service.InterviewScheduleService;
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
    private final InterviewScheduleService interviewScheduleService;

    @GetMapping("/college")
    public ResponseEntity<List<EmployerCollegeGetResponse>> getColleges() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getColleges());
    }

    @GetMapping("/dashboard")
    public ResponseEntity<EmployerDashboardResponse> getDashboard() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getDashboardSummary());
    }

    @PostMapping("/internship")
    public ResponseEntity<EmployerInternshipGetResponse> postInternship(@Valid @RequestBody EmployerInternshipPostRequest employerInternshipPostRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.postInternship(employerInternshipPostRequest));
    }

    @GetMapping("/internship")
    public ResponseEntity<List<EmployerInternshipGetResponse>> getInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getInternships());
    }

    @GetMapping("/application")
    public ResponseEntity<List<EmployerApplicationGetResponse>> getApplications() {
        return ResponseEntity.status(HttpStatus.OK).body(employerService.getApplications());
    }

    @PutMapping("/application/{applicationId}/status")
    public String updateApplicationStatus(@PathVariable("applicationId") Long applicationId, @RequestParam("status") ApplicationStatus status) {
        employerService.updateApplicationStatus(applicationId, status);
        return "Application status updated successfully";
    }

    @GetMapping("/interview")
    public ResponseEntity<List<EmployerInterviewScheduleResponse>> getInterviewSchedule() {
        return ResponseEntity.status(HttpStatus.OK).body(interviewScheduleService.getEmployerInterviewSchedule());
    }

    @PostMapping("/application/schedule-interview")
    public ResponseEntity<EmployerInterviewScheduleResponse> createInterviewSchedule(@Valid @RequestBody EmployerInterviewScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(interviewScheduleService.createInterviewSchedule(request));
    }

    @PostMapping("/application/{applicationId}/send-email")
    public ResponseEntity<String> sendEmailToApplicant(@PathVariable("applicationId") Long applicationId, @Valid @RequestBody EmployerApplicationSendEmailRequest request) {
        employerService.sendEmailToApplicant(applicationId, request);
        return ResponseEntity.status(HttpStatus.OK).body("Email sent successfully");
    }

}
