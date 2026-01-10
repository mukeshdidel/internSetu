package com.mukesh.internSetuBe.modules.student.entity;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

public interface StudentSkillRepo extends JpaRepository<StudentSkill, Long> {

    @Transactional
    void deleteByIdAndStudent(Long studentSkillId, Student referenceById);
}
