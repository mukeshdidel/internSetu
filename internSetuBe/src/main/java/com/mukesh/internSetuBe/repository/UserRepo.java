package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
