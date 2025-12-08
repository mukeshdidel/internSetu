package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.CollegeAdminInviteReqDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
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

    @PostMapping("/invite/college-admin")
    public ResponseEntity<String> inviteCollegeAdmin(@Valid @RequestBody CollegeAdminInviteReqDto inviteReqDto){
        authService.invite(inviteReqDto, Role.COLLEGE_ADMIN);
        return ResponseEntity.ok("invitation sent to head of college's email");
    }

}
