package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeRegisterRequest;
import com.mukesh.internSetuBe.modules.identity.dto.request.InviteRequest;
import com.mukesh.internSetuBe.modules.identity.entity.Role;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.modules.identity.service.AuthService;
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
    public ResponseEntity<College> registerCollege(@Valid @RequestBody CollegeRegisterRequest collegeRegisterRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(collegeService.createCollege(collegeRegisterRequest));
    }

    @PostMapping("/invite/college-admin")
    public ResponseEntity<String> inviteCollegeAdmin(@Valid @RequestBody InviteRequest inviteRequest){
        authService.invite(inviteRequest, Role.COLLEGE_ADMIN);
        return ResponseEntity.ok("invitation sent to head of college's email");
    }

}
