package com.mukesh.internSetuBe.repository;


import com.mukesh.internSetuBe.models.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompanyRepo extends JpaRepository<Company, Long> {
    Optional<Company> findByHrEmail(String email);
}
