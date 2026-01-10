package com.mukesh.internSetuBe.modules.student.entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentSocialLinksRepo extends JpaRepository<StudentSocialLink, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);

    Optional<StudentSocialLink> findByIdAndStudent(Long id, Student studentProfile);
}
