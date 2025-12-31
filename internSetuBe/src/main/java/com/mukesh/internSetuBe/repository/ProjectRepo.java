package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Project;
import com.mukesh.internSetuBe.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepo extends JpaRepository<Project, Long> {
    void deleteByIdAndStudent(Long id, Student studentProfile);
}
