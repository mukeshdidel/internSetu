package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.LoginReqDto;
import com.mukesh.internSetuBe.dto.request.StudentRegisterReqDto;
import com.mukesh.internSetuBe.dto.response.LoginResDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import com.mukesh.internSetuBe.repository.StudentRepo;
import com.mukesh.internSetuBe.repository.UserRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.DuplicateMappingException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final StudentRepo studentRepo;
    private final CollegeRepo collegeRepo;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;



    public void registerStudent(StudentRegisterReqDto studentRegisterReqDto) {
        Optional<User> existingUser = userRepo.findByEmail(studentRegisterReqDto.getEmail());

        if(existingUser.isPresent()){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with this email already exists");
        }

        College college = collegeRepo.findById(studentRegisterReqDto.getCollegeId()).orElseThrow(()-> new EntityNotFoundException("college with college_id does not exist"));

        if(!studentRegisterReqDto.getEmail().endsWith(college.getEmailDomain())){
            throw new BadCredentialsException("The email does not belong to selected college");
        }

        User user = userRepo.save(User.builder()
                        .email(studentRegisterReqDto.getEmail())
                        .password(passwordEncoder.encode(studentRegisterReqDto.getPassword()))
                        .activationToken(UUID.randomUUID().toString())
                        .role(Role.STUDENT)
                        .build()
        );

        Student student = studentRepo.save(Student.builder()
                        .user(user)
                        .college(college)
                        .prn(studentRegisterReqDto.getPrn())
                        .build()
        );

        String activationLink = "http://localhost:8080/api/v1/auth/activate?token=" + user.getActivationToken();
        String subject = "Activate your intern setu account";
        String body = "click on the link to activate your account: " + activationLink;

        emailService.sendMail(user.getEmail(), subject, body);

        System.out.println("student created");
    }

    public boolean activateAccount(String token) {
        return userRepo.findByActivationToken(token).map(profile -> {
            profile.setIsActive(true);
            userRepo.save(profile);
            return true;
        }).orElse(false);
    }

    public LoginResDto login(LoginReqDto loginReqDto) {
//        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginReqDto.getEmail(), loginReqDto.getPassword()));

        System.out.println(userService.isActivated(loginReqDto.getEmail()));
    }


}
