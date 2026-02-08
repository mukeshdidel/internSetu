package com.mukesh.internSetuBe.modules.student.repo;

import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.student.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.student.entity.Student;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface InternshipApplicationRepo extends JpaRepository<InternshipApplication, Long> {

    boolean existsByInternshipPostingAndStudent(@NotNull(message = "Internship ID cannot be null") InternshipPosting posting, Student referenceById);


    @Query("""
        SELECT a
        FROM InternshipApplication a
        LEFT JOIN FETCH a.approvedByTeacher t
        LEFT JOIN FETCH t.user u
        LEFT JOIN FETCH a.internshipPosting
        WHERE a.student.id = :userId
    """)
    List<InternshipApplication> findByStudentUserId(Long userId);

    Optional<InternshipApplication> findByIdAndStudent(Long id, Student referenceById);

    @Query("""
        SELECT a
        FROM InternshipApplication a
        LEFT JOIN FETCH a.student s
        LEFT JOIN FETCH s.user u
        LEFT JOIN FETCH a.internshipPosting i
        JOIN i.college c
        JOIN Teacher t ON c.id = t.college.id
        WHERE t.id = :userId
    """)
    List<InternshipApplication> findByTeacherUserId(Long userId);

    @Query("""
        SELECT a
        FROM InternshipApplication a
        LEFT JOIN FETCH a.student s
        LEFT JOIN FETCH a.internshipPosting i
        JOIN i.college c
        JOIN Teacher t ON c.id = t.college.id
        WHERE t.id = :userId
        AND a.id = :id
    """)
    InternshipApplication findByIdAndTeacherUserId(Long id, Long userId);
}
