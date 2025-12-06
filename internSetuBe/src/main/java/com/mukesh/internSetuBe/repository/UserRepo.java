package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    Optional<User> findByActivationToken(String activationToken);

    @Query("SELECT u.isActive FROM User u WHERE u.email = :email")
    Boolean findIsActiveByEmail(@Param("email") String email);

}
