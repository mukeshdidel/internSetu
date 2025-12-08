package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeAdminInviteReqDto;
import com.mukesh.internSetuBe.dto.request.InviteReqDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/college-admin")
public class CollegeAdminController {

    private final AuthService authService;


    @GetMapping("/invite/teacher")
    public ResponseEntity<String> inviteTeacher(@Valid @RequestParam String email ){
        authService.inviteStaff(email, Role.TEACHER);
        return ResponseEntity.ok("invitation sent to teacher's email");
    }

    @GetMapping("/invite/tpo")
    public ResponseEntity<String> inviteTpo(@Valid @RequestParam String email){
        authService.inviteStaff(email, Role.TPO);
        return ResponseEntity.ok("invitation sent to tpo's email");
    }

}
