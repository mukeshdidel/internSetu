package com.mukesh.internSetuBe.modules.student.repo;

import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.student.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.student.entity.Student;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternshipApplicationRepo extends JpaRepository<InternshipApplication, Long> {

    boolean existsByInternshipPostingAndStudent(@NotNull(message = "Internship ID cannot be null") InternshipPosting posting, Student referenceById);
}
