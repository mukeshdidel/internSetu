package com.mukesh.internSetuBe.modules.interview.repo;

import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InterviewScheduleRepo extends JpaRepository<InterviewSchedule, Long> {

    @Query("""
    SELECT i
    FROM InterviewSchedule i
    JOIN FETCH i.application a
    JOIN FETCH a.internshipPosting p
    JOIN FETCH a.student s
    JOIN FETCH s.user
    JOIN FETCH p.college
    JOIN FETCH i.interviewer e
    JOIN FETCH e.user
    WHERE e.user.id = :userId
""")
    List<InterviewSchedule> findByEmployerUserId(@Param("userId") Long userId);

    @Query("""
    SELECT i
    FROM InterviewSchedule i
    JOIN FETCH i.application a
    LEFT JOIN FETCH a.questionResponses
    LEFT JOIN FETCH a.approvedByTeacher t
    LEFT JOIN FETCH t.user
    JOIN FETCH a.internshipPosting p
    JOIN FETCH a.student s
    JOIN FETCH s.user
    JOIN FETCH p.college
    JOIN FETCH i.interviewer e
    JOIN FETCH e.user
    WHERE s.user.id = :userId
""")
    List<InterviewSchedule> findByStudentUserId(@Param("userId") Long userId);
}
