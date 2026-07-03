package com.mukesh.internSetuBe.modules.employer.repo;

import com.mukesh.internSetuBe.modules.employer.entity.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface EmployerRepo extends JpaRepository<Employer, Long> {
    Optional<Employer> findByUserId(Long userId);

    List<Employer> findByCompanyId(Long companyId);
}
