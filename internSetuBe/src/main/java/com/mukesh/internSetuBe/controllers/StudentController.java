package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CertificatePostReqDto;
import com.mukesh.internSetuBe.dto.request.ProjectPostReqDto;
import com.mukesh.internSetuBe.dto.request.StudentIdentityUpdateReqDto;
import com.mukesh.internSetuBe.dto.response.CertificatePostResDto;
import com.mukesh.internSetuBe.dto.response.ProjectPostResDto;
import com.mukesh.internSetuBe.dto.response.StudentInternshipGetResDto;
import com.mukesh.internSetuBe.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;


    // profile --------------------------------------------------------------------------------------------------------

    @PutMapping("/profile/identity")
    public String updateProfile(@Valid @RequestBody StudentIdentityUpdateReqDto studentIdentityUpdateReqDto){
        studentService.updateProfileIdentity(studentIdentityUpdateReqDto);
        return "profile updated";
    }

    @PostMapping("/profile/skill/{id}")
    public String addSkill(@PathVariable Long id ){
        studentService.addSkill(id);
        return "skill Added";
    }

    @DeleteMapping("/profile/skill/{id}")
    public String deleteSkill(@PathVariable Long id) {
        studentService.removeSkill(id);
        return "skilled removed";
    }


    @PostMapping("/profile/social/{id}")
    public String addSocial(@RequestParam String link, @PathVariable Long id) {
        studentService.addSocial(id, link);
        return "link added";
    }


    @PutMapping("/profile/social/{id}")
    public String updateSocial(@RequestParam String link, @PathVariable Long id) {
        studentService.updateSocial(id, link);
        return "link updated";
    }

    @DeleteMapping("/profile/social/{id}")
    public String deleteSocial(@PathVariable Long id) {
        studentService.removeSocial(id);
        return "link deleted";
    }

    @PutMapping("/profile/about")
    public String updateAbout(@RequestParam String about) {
        studentService.updateAbout(about);
        return "about updated";
    }

    @PostMapping("/profile/project")
    public ResponseEntity<ProjectPostResDto> addProject(@Valid @RequestBody ProjectPostReqDto projectPostReqDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addProject(projectPostReqDto));
    }

    @DeleteMapping("/profile/project/{id}")
    public String deleteProject(@PathVariable Long id){
        studentService.deleteProject(id);
        return "project deleted";
    }

    @PostMapping("/profile/certificate")
    public ResponseEntity<CertificatePostResDto> addCertificate(@Valid @RequestBody CertificatePostReqDto certificatePostReqDto) {
        return  ResponseEntity.status(HttpStatus.CREATED).body(studentService.addCertificate(certificatePostReqDto));
    }

    @DeleteMapping("/profile/certificate/{id}")
    public String deleteCertificate(@PathVariable Long id) {
        studentService.deleteCertificate(id);
        return "certificate deleted";
    }



    // internships -----------------------------------------------------------------------------------------------------

    @GetMapping("/internship")
    public ResponseEntity<List<StudentInternshipGetResDto>> getInternships() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getInternships());
    }


}
