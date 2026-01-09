package com.mukesh.internSetuBe.modules.identity.service;


import com.mukesh.internSetuBe.dto.request.*;
import com.mukesh.internSetuBe.dto.response.EmployerRegisterResponse;
import com.mukesh.internSetuBe.modules.identity.dto.request.AcceptInviteRequest;
import com.mukesh.internSetuBe.modules.identity.dto.response.LoginResponse;
import com.mukesh.internSetuBe.modules.identity.entity.Invitation;
import com.mukesh.internSetuBe.modules.identity.mapper.UserMapper;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentRegisterResponse;
import com.mukesh.internSetuBe.modules.identity.entity.Role;
import com.mukesh.internSetuBe.exceptions.custom.AccountNotActiveException;
import com.mukesh.internSetuBe.models.*;
import com.mukesh.internSetuBe.modules.identity.dto.request.InviteRequest;
import com.mukesh.internSetuBe.modules.identity.dto.request.LoginRequest;
import com.mukesh.internSetuBe.modules.identity.dto.request.ResetPasswordRequest;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.entity.UserRepo;
import com.mukesh.internSetuBe.modules.student.dto.request.StudentRegisterRequest;
import com.mukesh.internSetuBe.modules.student.entity.Student;
import com.mukesh.internSetuBe.modules.student.entity.StudentRepo;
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

    // mappers

    private final UserMapper userMapper;

    @Value("${frontend.url}")
    private String frontendUrl;



    @Transactional
    public StudentRegisterResponse registerStudent(StudentRegisterRequest studentRegisterRequest) {
        Optional<User> existingUser = userRepo.findByEmail(studentRegisterRequest.email(), User.class);

        if(existingUser.isPresent()){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with this email already exists");
        }

        College college = collegeRepo.findById(studentRegisterRequest.collegeId()).orElseThrow(()-> new EntityNotFoundException("college with college_id does not exist"));

        if(!studentRegisterRequest.email().endsWith(college.getEmailDomain())){
            throw new BadCredentialsException("The email does not belong to selected college");
        }

        User user = userMapper.toEntity(studentRegisterRequest);
        user.setPassword(passwordEncoder.encode(studentRegisterRequest.password()));
        user.setActivationToken(UUID.randomUUID().toString());

        user = userRepo.save(user);

        Student student = studentRepo.save(Student.builder()
                        .user(user)
                        .college(college)
                        .prn(studentRegisterRequest.prn())
                        .build()
        );

        String activationLink = "http://localhost:8080/api/v1/auth/activate?token=" + user.getActivationToken();
        String subject = "Activate your intern setu account";
        String body = "click on the link to activate your account: " + activationLink;


        emailService.sendMail(user.getEmail(), subject, body);

        return userMapper.toStudentRegisterResponse(user);
    }

    public boolean activateAccount(String token) {
        return userRepo.findByActivationToken(token).map(profile -> {
            profile.setIsActive(true);
            userRepo.save(profile);
            return true;
        }).orElse(false);
    }


    public LoginResponse login(LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));

        if(!userRepo.findIsActiveByEmail(loginRequest.email())){
            throw new AccountNotActiveException();
        }

        User user = (User) authentication.getPrincipal();

        assert user != null;

        String token = jwtUtils.generateJwtToken(user);

        return userMapper.toLoginResponse(token);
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

    public void resetPass(@Valid ResetPasswordRequest resetPasswordRequest) {
        UserOnlyProjection user = userRepo.findByResetPassToken(resetPasswordRequest.resetToken()).orElseThrow(()-> new EntityNotFoundException("user not found with token"));
        userRepo.updatePasswordByEmail(passwordEncoder.encode(resetPasswordRequest.password()), user.getEmail());
    }

    @Transactional
    public EmployerRegisterResponse registerCompany(CompanyRegisterRequest companyRegisterRequest) {
        Optional<User> existingUser = userRepo.findByEmail(companyRegisterRequest.email(), User.class);

        if(existingUser.isPresent()){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with this email already exists");
        }

        User user = userMapper.toEntity(companyRegisterRequest);
        user.setPassword(passwordEncoder.encode(companyRegisterRequest.password()));
        user.setActivationToken(UUID.randomUUID().toString());
        user = userRepo.save(user);

        Company company = companyRepo.save(
                Company
                        .builder()
                        .name(companyRegisterRequest.companyName())
                        .hrEmail(user.getEmail())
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

        return userMapper.toEmployerRegisterResponse(user);
    }

    @Transactional
    public void invite(InviteRequest inviteRequest, Role role) {
        if(userRepo.existsByEmail(inviteRequest.email())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "user with email already exists");
        }

        if(invitationRepo.existsByCollegeIdAndEmail(inviteRequest.collegeId(), inviteRequest.email())){
            throw new DuplicateMappingException(DuplicateMappingException.Type.ENTITY, "invitation with email and college already exists");
        }

        College college = collegeRepo.findById(inviteRequest.collegeId()).orElseThrow(()-> new EntityNotFoundException("college with college id not found"));

        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusHours(48);

        Invitation invitation = invitationRepo.save(
                Invitation
                        .builder()
                        .email(inviteRequest.email())
                        .token(token)
                        .expiresAt(expiresAt)
                        .role(role)
                        .college(college)
                        .build()
        );

        String link = frontendUrl + "/accept-invite?token=" + token;
        String subject = "Invitation for inter setu";
        String body = "invite link to join intern setu "  + link;

        emailService.sendMail(inviteRequest.email(), subject, body);
    }

    public void inviteStaff(String email, Role role) {
        User currentUser = userService.getCurrentUser(User.class);
        invite(new InviteRequest(currentUser.getPlacementCellProfile().getCollege().getId(), email), role);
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
    public void acceptInvite(AcceptInviteRequest acceptInviteRequest)  {
        Invitation invitation = invitationRepo.findByToken(acceptInviteRequest.token()).orElseThrow(()-> new EntityNotFoundException("invitation not found with token"));
        if(invitation.isExpired()){
            throw new CredentialsExpiredException("the token is expired");
        }
        User user = userRepo.save(
                userMapper.toEntity(
                        invitation,
                        passwordEncoder.encode(acceptInviteRequest.password())
                )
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
