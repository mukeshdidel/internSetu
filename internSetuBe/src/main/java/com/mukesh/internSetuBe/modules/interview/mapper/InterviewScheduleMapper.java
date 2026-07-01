package com.mukesh.internSetuBe.modules.interview.mapper;


import com.mukesh.internSetuBe.modules.internship.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.interview.dto.response.EmployerInterviewScheduleResponse;
import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentInterviewGetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {
            InternshipMapper.class
        }
)
public interface InterviewScheduleMapper {


    @Mapping(target = "application", source = "interviewSchedule.application")
    EmployerInterviewScheduleResponse toEmployerInterviewScheduleResponse(InterviewSchedule interviewSchedule);
    List<EmployerInterviewScheduleResponse> toEmployerInterviewScheduleResponseList(List<InterviewSchedule> interviewSchedules);

    @Mapping(target = "application", source = "interviewSchedule.application")
    StudentInterviewGetResponse toStudentInterviewGetResponse(InterviewSchedule interviewSchedule);
    List<StudentInterviewGetResponse> toStudentInterviewGetResponseList(List<InterviewSchedule> interviewSchedules);
}
