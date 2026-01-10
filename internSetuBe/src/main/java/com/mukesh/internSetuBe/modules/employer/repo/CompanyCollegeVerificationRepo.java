package com.mukesh.internSetuBe.modules.employer.repo;

import com.mukesh.internSetuBe.modules.employer.entity.Company;
import com.mukesh.internSetuBe.modules.employer.entity.CompanyCollegeVerification;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CompanyCollegeVerificationRepo extends JpaRepository<CompanyCollegeVerification, Long> {


    Optional<CompanyCollegeVerification> findByCollegeAndCompany(College college, Company company);

    @Query("SELECT v FROM Employer e JOIN e.company c JOIN c.companyCollegeVerification v JOIN FETCH v.college WHERE e.id = :userId")
    List<CompanyCollegeVerification> findByEmployerUserId(Long userId);

    @Query("SELECT v FROM PlacementCell p JOIN p.college c JOIN c.companyCollegeVerification v JOIN FETCH v.company WHERE p.id = :userId")
    List<CompanyCollegeVerification> findByPlacementCellUserId(Long userId);

    @Query("SELECT v FROM PlacementCell p JOIN p.college c JOIN c.companyCollegeVerification v WHERE p.id = :userId AND v.company.id = :companyId ")
    Optional<CompanyCollegeVerification> findByTpoUserIdAndCompanyId(Long userId, Long companyId);

}
