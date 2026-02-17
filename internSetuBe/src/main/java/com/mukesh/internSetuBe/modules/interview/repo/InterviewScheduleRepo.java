package com.mukesh.internSetuBe.modules.interview.repo;

import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InterviewScheduleRepo extends JpaRepository<InterviewSchedule, Long> {

    @Query("""
            SELECT is
            FROM interviewSchedule is
            JOIN FETCH is.application a
            JOIN FETCH 
        """)
    List<InterviewSchedule> findByEmployerUserId(Long userId);
}
