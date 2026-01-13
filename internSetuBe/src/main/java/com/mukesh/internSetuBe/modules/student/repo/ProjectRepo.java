package com.mukesh.internSetuBe.modules.student.entity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepo extends JpaRepository<Project, Long> {

    
    void deleteByIdAndStudent(Long id, Student studentProfile);
}
