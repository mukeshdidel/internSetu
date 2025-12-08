package com.mukesh.internSetuBe.repository;

import com.mukesh.internSetuBe.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {

}
