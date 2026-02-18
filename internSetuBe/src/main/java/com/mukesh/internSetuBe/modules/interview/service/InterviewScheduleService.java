package com.mukesh.internSetuBe.modules.interview.service;

import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.interview.dto.response.EmployerInterviewScheduleResponse;
import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import com.mukesh.internSetuBe.modules.interview.mapper.InterviewScheduleMapper;
import com.mukesh.internSetuBe.modules.interview.repo.InterviewScheduleRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class InterviewScheduleService {

    private final UserService userService;

    private final InterviewScheduleRepo interviewScheduleRepo;

    private final InterviewScheduleMapper interviewScheduleMapper;

    public List<EmployerInterviewScheduleResponse> getEmployerInterviewSchedule(Long applicationId) {
        Long userId = userService.getCurrentUserId();
        List<InterviewSchedule> interviewSchedules =  interviewScheduleRepo.findByEmployerUserId(userId);
        return interviewScheduleMapper.toEmployerInterviewScheduleResponseList(interviewSchedules);
    }
}
