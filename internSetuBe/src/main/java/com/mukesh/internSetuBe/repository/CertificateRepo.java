package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Certificate;
import com.mukesh.internSetuBe.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepo extends JpaRepository<Certificate, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);
}
