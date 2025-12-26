package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.StudentSocialLinks;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentSocialLinksRepo extends JpaRepository<StudentSocialLinks, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);

    Optional<StudentSocialLinks> findByIdAndStudent(Long id, Student studentProfile);
}
