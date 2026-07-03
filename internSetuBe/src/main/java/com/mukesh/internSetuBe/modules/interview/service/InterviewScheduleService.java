package com.mukesh.internSetuBe.modules.interview.service;

import com.mukesh.internSetuBe.modules.application.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.application.repo.InternshipApplicationRepo;
import com.mukesh.internSetuBe.modules.employer.entity.Employer;
import com.mukesh.internSetuBe.modules.employer.repo.EmployerRepo;
import com.mukesh.internSetuBe.enums.NotificationType;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.interview.dto.request.EmployerInterviewScheduleRequest;
import com.mukesh.internSetuBe.modules.interview.dto.response.EmployerInterviewScheduleResponse;
import com.mukesh.internSetuBe.modules.interview.entity.InterviewSchedule;
import com.mukesh.internSetuBe.modules.interview.enums.ScheduleStatus;
import com.mukesh.internSetuBe.modules.interview.mapper.InterviewScheduleMapper;
import com.mukesh.internSetuBe.modules.interview.repo.InterviewScheduleRepo;
import com.mukesh.internSetuBe.modules.student.dto.response.StudentInterviewGetResponse;
import com.mukesh.internSetuBe.modules.notification.service.NotificationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class InterviewScheduleService {

    private final UserService userService;
    private final EmployerRepo employerRepo;
    private final InternshipApplicationRepo internshipApplicationRepo;
    private final InterviewScheduleRepo interviewScheduleRepo;
    private final InterviewScheduleMapper interviewScheduleMapper;
    private final NotificationService notificationService;

    public List<EmployerInterviewScheduleResponse> getEmployerInterviewSchedule() {
        Long userId = userService.getCurrentUserId();
        List<InterviewSchedule> interviewSchedules =  interviewScheduleRepo.findByEmployerUserId(userId);
        return interviewScheduleMapper.toEmployerInterviewScheduleResponseList(interviewSchedules);
    }

    public List<StudentInterviewGetResponse> getStudentInterviewSchedule() {
        Long userId = userService.getCurrentUserId();
        List<InterviewSchedule> interviewSchedules = interviewScheduleRepo.findByStudentUserId(userId);
        return interviewScheduleMapper.toStudentInterviewGetResponseList(interviewSchedules);
    }

    public EmployerInterviewScheduleResponse createInterviewSchedule(EmployerInterviewScheduleRequest request) {
        Long userId = userService.getCurrentUserId();

        Employer employer = employerRepo.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException("Employer not found"));

        InternshipApplication application = internshipApplicationRepo.findById(request.applicationId())
                .orElseThrow(() -> new EntityNotFoundException("Application not found"));


        InterviewSchedule interviewSchedule = InterviewSchedule.builder()
                .application(application)
                .interviewer(employer)
                .title(request.title())
                .interviewType(request.interviewType())
                .startTime(request.startTime())
                .endTime(request.endTime())
                .meetingLink(request.meetingLink())
                .scheduleStatus(ScheduleStatus.SCHEDULED)
                .build();


        InterviewSchedule savedSchedule = interviewScheduleRepo.save(interviewSchedule);

    notificationService.createNotification(
        application.getStudent().getUser(),
        "Interview scheduled",
        "An interview has been scheduled for " + application.getInternshipPosting().getTitle(),
        NotificationType.INTERVIEW_SCHEDULED,
        "/student/interviews"
    );
        return interviewScheduleMapper.toEmployerInterviewScheduleResponse(savedSchedule);
    }
}
