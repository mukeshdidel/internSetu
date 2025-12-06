package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public boolean isActivated(String email) {
        return userRepo.findIsActiveByEmail(email);
    }
}
