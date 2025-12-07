package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.EmployerRegisterReqDto;
import com.mukesh.internSetuBe.dto.request.LoginReqDto;
import com.mukesh.internSetuBe.dto.request.ResetPasswordReqDto;
import com.mukesh.internSetuBe.dto.request.StudentRegisterReqDto;
import com.mukesh.internSetuBe.dto.response.EmployerRegisterResDto;
import com.mukesh.internSetuBe.dto.response.LoginResDto;
import com.mukesh.internSetuBe.dto.response.StudentRegisterResDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.exceptions.custom.AccountNotActiveException;
import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.models.Employer;
import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.CollegeRepo;
import com.mukesh.internSetuBe.repository.EmployerRepo;
import com.mukesh.internSetuBe.repository.StudentRepo;
import com.mukesh.internSetuBe.repository.UserRepo;
import com.mukesh.internSetuBe.utils.JwtUtils;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.DuplicateMappingException;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
    private final JwtUtils jwtUtils;
    private final EmployerRepo employerRepo;



    public StudentRegisterResDto registerStudent(StudentRegisterReqDto studentRegisterReqDto) {
        Optional<User> existingUser = userRepo.findByEmail(studentRegisterReqDto.getEmail(), User.class);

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

        return StudentRegisterResDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .role(user.getRole())
                .build();
    }

    public boolean activateAccount(String token) {
        return userRepo.findByActivationToken(token).map(profile -> {
            profile.setIsActive(true);
            userRepo.save(profile);
            return true;
        }).orElse(false);
    }

    public LoginResDto login(LoginReqDto loginReqDto) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginReqDto.getEmail(), loginReqDto.getPassword()));

        if(!userRepo.findIsActiveByEmail(loginReqDto.getEmail())){
            throw new AccountNotActiveException();
        }

        User user = (User) authentication.getPrincipal();

        assert user != null;

        String token = jwtUtils.generateJwtToken(user);

        return LoginResDto.builder()
                .token(token)
                .build();
    }

    public void sendResetPassLink(String email) {

        if(!userRepo.existsByEmail(email)) {
            throw new EntityNotFoundException("user with email not found");
        }

        String resetPassToken = UUID.randomUUID().toString();

        userRepo.updatePassTokenByEmail(resetPassToken, LocalDateTime.now().plusMinutes(5), email);

        String link  = "http://localhost:8080/api/v1/auth/reset-password?token=" + resetPassToken;

        String subject = "Password Reset OTP for Intern Setu";
        String body = "Reset password Click here " + link  + "\nValid for 5 minutes.";
        emailService.sendMail(email, subject, body);

    }

    public void resetPass(@Valid ResetPasswordReqDto resetPasswordReqDto) {
        UserOnlyProjection user = userRepo.findByResetPassToken(resetPasswordReqDto.getResetToken()).orElseThrow(()-> new EntityNotFoundException("user not found with token"));
        userRepo.updatePasswordByEmail(passwordEncoder.encode(resetPasswordReqDto.getPassword()), user.getEmail());
    }

    public @Nullable EmployerRegisterResDto registerEmployer(EmployerRegisterReqDto employerRegisterReqDto) {
        Optional<User> existingUser = userRepo.findByEmail(employerRegisterReqDto.getEmail(), User.class);

        if(existingUser.isPresent()){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with this email already exists");
        }

        User user = userRepo.save(User.builder()
                .email(employerRegisterReqDto.getEmail())
                .password(passwordEncoder.encode(employerRegisterReqDto.getPassword()))
                .activationToken(UUID.randomUUID().toString())
                .role(Role.STUDENT)
                .build()
        );

        Employer employer = employerRepo.save(
                Employer.builder()
                        .companyName(employerRegisterReqDto.getCompanyName())
                        .websiteUrl(employerRegisterReqDto.getWebsiteUrl())
                        .cinNumber(employerRegisterReqDto.getCinNumber())
                        .contactPersonName(employerRegisterReqDto.getContactPersonName())
                        .designation(employerRegisterReqDto.getDesignation())
                        .contactPhone(employerRegisterReqDto.getContactPhone())
                        .build()
                );

        String activationLink = "http://localhost:8080/api/v1/auth/activate?token=" + user.getActivationToken();
        String subject = "Activate your intern setu account";
        String body = "click on the link to activate your account: " + activationLink;

        emailService.sendMail(user.getEmail(), subject, body);

        return EmployerRegisterResDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .role(user.getRole())
                .build();
    }

    public void createCollegeAdmin() {

    }

}
