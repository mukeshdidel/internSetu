package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface EmployerRepo extends JpaRepository<Employer, Long> {
}
