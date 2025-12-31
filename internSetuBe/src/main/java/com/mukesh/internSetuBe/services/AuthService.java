package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.*;
import com.mukesh.internSetuBe.dto.response.EmployerRegisterResDto;
import com.mukesh.internSetuBe.dto.response.LoginResDto;
import com.mukesh.internSetuBe.dto.response.StudentRegisterResDto;
import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.exceptions.custom.AccountNotActiveException;
import com.mukesh.internSetuBe.models.*;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.*;
import com.mukesh.internSetuBe.utils.JwtUtils;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.DuplicateMappingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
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
    private final InvitationRepo invitationRepo;
    private final PlacementCellRepo placementCellRepo;
    private final CompanyRepo companyRepo;
    private final TeacherRepo teacherRepo;

    @Value("${frontend.url}")
    private String frontendUrl;



    @Transactional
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

    @Transactional
    public EmployerRegisterResDto registerCompany(CompanyRegisterReqDto companyRegisterReqDto) {
        Optional<User> existingUser = userRepo.findByEmail(companyRegisterReqDto.getEmail(), User.class);

        if(existingUser.isPresent()){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with this email already exists");
        }

        User user = userRepo.save(User.builder()
                .email(companyRegisterReqDto.getEmail())
                .password(passwordEncoder.encode(companyRegisterReqDto.getPassword()))
                .activationToken(UUID.randomUUID().toString())
                .role(Role.HR)
                .build()
        );

        Company company = companyRepo.save(
                Company
                        .builder()
                        .name(companyRegisterReqDto.getCompanyName())
                        .HrEmail(user.getEmail())
                        .build()
        );

        Employer employer = employerRepo.save(
                Employer
                        .builder()
                        .company(company)
                        .user(user)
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

    @Transactional
    public void invite(InviteReqDto inviteReqDto, Role role) {
        if(userRepo.existsByEmail(inviteReqDto.getEmail())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with email already exists");
        }

        if(invitationRepo.existsByCollegeIdAndEmail(inviteReqDto.getCollegeId(), inviteReqDto.getEmail())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "invitation with email and college already exists");
        }

        College college = collegeRepo.findById(inviteReqDto.getCollegeId()).orElseThrow(()-> new EntityNotFoundException("college with college id not found"));

        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusHours(48);

        Invitation invitation = invitationRepo.save(
                Invitation
                        .builder()
                        .email(inviteReqDto.getEmail())
                        .token(token)
                        .expiresAt(expiresAt)
                        .role(role)
                        .college(college)
                        .build()
        );

        String link = frontendUrl + "/accept-invite?token=" + token;
        String subject = "Invitation for inter setu";
        String body = "invite link to join intern setu "  + link;

        emailService.sendMail(inviteReqDto.getEmail(), subject, body);
    }

    public void inviteStaff(String email, Role role) {
        User currentUser = userService.getCurrentUser(User.class);
        invite(new InviteReqDto(currentUser.getPlacementCellProfile().getCollege().getId(), email), role);
    }

    @Transactional
    public void inviteRecruiter(String email) {
        User currentUser = userService.getCurrentUser(User.class);

        if(userRepo.existsByEmail(email)){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with email already exists");
        }

        Company company = companyRepo.findByHrEmail(currentUser.getEmail()).orElseThrow(()-> new EntityNotFoundException("can't find company with hrEmail"));

        if(invitationRepo.existsByCompanyIdAndEmail( company.getId() , email)){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "invitation with email and college already exists");
        }

        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusHours(48);

        Invitation invitation = invitationRepo.save(
                Invitation
                        .builder()
                        .email(email)
                        .token(token)
                        .expiresAt(expiresAt)
                        .role(Role.RECRUITER)
                        .company(company)
                        .build()
        );

        String link = "http://localhost:8080/api/v1/auth/accept-invite?token=" + token;
        String subject = "Invitation for inter setu";
        String body = "invite link to join intern setu "  + link;

        emailService.sendMail(email, subject, body);

    }

    @Transactional
    public void acceptInvite(AcceptInviteReqDto acceptInviteReqDto)  {
        Invitation invitation = invitationRepo.findByToken(acceptInviteReqDto.getToken()).orElseThrow(()-> new EntityNotFoundException("invitation not found with token"));
        if(invitation.isExpired()){
            throw new CredentialsExpiredException("the token is expired");
        }
        User user = userRepo.save(
                User
                        .builder()
                        .email(invitation.getEmail())
                        .role(invitation.getRole())
                        .password(passwordEncoder.encode(acceptInviteReqDto.getPassword()))
                        .isActive(true)
                        .build()
        );
        if(invitation.getRole() == Role.COLLEGE_ADMIN || invitation.getRole() == Role.TPO) {
            PlacementCell tpo = placementCellRepo.save(
                    PlacementCell
                            .builder()
                            .user(user)
                            .college(invitation.getCollege())
                            .build()
            );
        }
        else if(invitation.getRole() == Role.TEACHER) {
            Teacher teacher = teacherRepo.save(
                    Teacher
                            .builder()
                            .user(user)
                            .college(invitation.getCollege())
                            .build()
            );
        } else if (invitation.getRole() == Role.RECRUITER) {
            Employer employer = employerRepo.save(
              Employer
                      .builder()
                      .user(user)
                      .company(invitation.getCompany())
                      .build()
            );
        }

        invitationRepo.delete(invitation);

    }
}
