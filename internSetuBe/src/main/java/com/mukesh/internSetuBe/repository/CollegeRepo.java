package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CollegeRepo extends JpaRepository<College, Long> {

    boolean existsByEmailDomain(String emailDomain);
}
