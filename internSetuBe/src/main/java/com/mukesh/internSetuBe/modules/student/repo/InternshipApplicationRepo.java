package com.mukesh.internSetuBe.modules.student.repo;

import com.mukesh.internSetuBe.modules.student.entity.InternshipApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternshipApplicationRepo extends JpaRepository<InternshipApplication, Long> {
}
