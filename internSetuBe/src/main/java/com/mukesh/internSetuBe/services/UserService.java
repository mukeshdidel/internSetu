package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public boolean isActivated(String email) {
        return userRepo.findIsActiveByEmail(email);
    }

    public UserOnlyProjection getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return userRepo.findByEmail(authentication.getName(), UserOnlyProjection.class).orElseThrow(()-> new UsernameNotFoundException("user with email not found"));
    }
}
