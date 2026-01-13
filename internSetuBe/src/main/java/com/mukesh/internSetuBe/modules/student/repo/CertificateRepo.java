package com.mukesh.internSetuBe.modules.student.entity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepo extends JpaRepository<Certificate, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);
}
