package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.StudentIdentityUpdateReqDto;
import com.mukesh.internSetuBe.services.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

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
}
