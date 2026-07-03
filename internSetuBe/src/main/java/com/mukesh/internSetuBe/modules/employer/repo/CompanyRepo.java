package com.mukesh.internSetuBe.modules.employer.repo;


import com.mukesh.internSetuBe.modules.employer.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepo extends JpaRepository<Company, Long> {
    Optional<Company> findByHrEmail(String email);


    @Query("SELECT e.company.id FROM Employer e WHERE e.id = :userId")
    Optional<Long> findIdByUserId(@Param("userId") Long userId);

    List<Company> findByEmployers_Id(Long employerId);

}
