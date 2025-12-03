package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
