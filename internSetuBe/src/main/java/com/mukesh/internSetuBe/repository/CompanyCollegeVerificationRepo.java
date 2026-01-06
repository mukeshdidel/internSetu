package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.College;
import com.mukesh.internSetuBe.models.Company;
import com.mukesh.internSetuBe.models.CompanyCollegeVerification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyCollegeVerificationRepo extends JpaRepository<CompanyCollegeVerification, Long> {
    Optional<CompanyCollegeVerification> findByCollegeAndCompany(College college, Company company);
}
