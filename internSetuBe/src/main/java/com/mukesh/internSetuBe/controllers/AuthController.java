package com.mukesh.internSetuBe.controllers;


import com.mukesh.internSetuBe.dto.request.LoginReqDto;
import com.mukesh.internSetuBe.dto.request.StudentRegisterReqDto;
import com.mukesh.internSetuBe.dto.response.LoginResDto;
import com.mukesh.internSetuBe.services.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @PostMapping("/register/student")
    public void registerStudent(@Valid @RequestBody StudentRegisterReqDto studentRegisterReqDto){
        authService.registerStudent(studentRegisterReqDto);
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


}
