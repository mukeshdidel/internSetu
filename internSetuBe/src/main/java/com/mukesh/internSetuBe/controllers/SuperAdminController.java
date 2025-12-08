package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeRegisterReqDto;
import com.mukesh.internSetuBe.dto.request.InviteReqDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.services.AuthService;
import com.mukesh.internSetuBe.services.CollegeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/super-admin")
public class SuperAdminController {

    private final AuthService authService;
    private final CollegeService collegeService;

    @PostMapping("/register-college")
    public ResponseEntity<College> registerCollege(@Valid @RequestBody CollegeRegisterReqDto collegeRegisterReqDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(collegeService.createCollege(collegeRegisterReqDto));
    }

    @PostMapping("/invite/college-admin")
    public ResponseEntity<String> inviteCollegeAdmin(@Valid @RequestBody InviteReqDto inviteReqDto){
        authService.invite(inviteReqDto, Role.COLLEGE_ADMIN);
        return ResponseEntity.ok("invitation sent to head of college's email");
    }

}
