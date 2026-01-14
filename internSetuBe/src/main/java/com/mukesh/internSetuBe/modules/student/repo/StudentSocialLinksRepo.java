package com.mukesh.internSetuBe.modules.student.repo;

import com.mukesh.internSetuBe.modules.student.entity.Student;
import com.mukesh.internSetuBe.modules.student.entity.StudentSocialLink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;



@Repository
public interface StudentSocialLinksRepo extends JpaRepository<StudentSocialLink, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);

    Optional<StudentSocialLink> findByIdAndStudent(Long id, Student studentProfile);
}
