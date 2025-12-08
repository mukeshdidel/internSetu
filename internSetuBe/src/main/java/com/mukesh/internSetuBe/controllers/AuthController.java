package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.*;
import com.mukesh.internSetuBe.dto.response.EmployerRegisterResDto;
import com.mukesh.internSetuBe.dto.response.LoginResDto;
import com.mukesh.internSetuBe.dto.response.StudentRegisterResDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.services.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.NotActiveException;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @PostMapping("/register/student")
    public ResponseEntity<StudentRegisterResDto> registerStudent(@Valid @RequestBody StudentRegisterReqDto studentRegisterReqDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerStudent(studentRegisterReqDto));
    }

    @GetMapping("/activate")
    public ResponseEntity<String> activateAccount(@RequestParam  String token) {
        boolean isActivated = authService.activateAccount(token);
        if(isActivated){
            return ResponseEntity.ok("your profile is activated");
        }
        else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("token not found or already used");
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResDto> login(@Valid @RequestBody LoginReqDto loginReqDto) {
        return ResponseEntity.ok(authService.login(loginReqDto));
    }


    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@Valid @RequestBody ForgotPassEmailReqDto forgotPassEmailReqDto) {
        authService.sendResetPassLink(forgotPassEmailReqDto.getEmail());
        return ResponseEntity.ok("link sent");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordReqDto resetPasswordReqDto){

        authService.resetPass(resetPasswordReqDto);
        return ResponseEntity.ok("password is changed");
    }

    @PostMapping("/register/employer")
    public ResponseEntity<EmployerRegisterResDto> registerEmployer(@Valid @RequestBody EmployerRegisterReqDto employerRegisterReqDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerEmployer(employerRegisterReqDto));
    }


    @PostMapping("/accept-invite")
    public ResponseEntity<String> acceptInvite(@Valid @RequestBody AcceptInviteReqDto acceptInviteReqDto) {
        authService.acceptInvite(acceptInviteReqDto);
        return ResponseEntity.ok("created");
    }

}
