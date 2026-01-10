package com.mukesh.internSetuBe.modules.employer.repo;

import com.mukesh.internSetuBe.modules.employer.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.placementCell.entity.College;
import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InternshipPostingRepo extends JpaRepository<InternshipPosting, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE InternshipPosting i SET i.status = :status WHERE i.id = :id AND i.college = :college")
    void updateStatusByIdAndTpo(InternshipStatus status, Long id, College college);

    List<InternshipPosting> findByCollege(College college);

    List<InternshipPosting> findByCollegeAndStatus(College college, InternshipStatus status);


    @Query("SELECT i FROM Employer e JOIN e.company c JOIN FETCH c.internshipPostings i JOIN FETCH e.college WHERE e.id = :userId")
    List<InternshipPosting> findByEmployerUserId(Long userId);
}
