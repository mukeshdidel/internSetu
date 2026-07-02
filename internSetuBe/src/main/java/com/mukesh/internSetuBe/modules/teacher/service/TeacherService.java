package com.mukesh.internSetuBe.modules.teacher.service;


import com.mukesh.internSetuBe.modules.internship.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.application.enums.ApplicationStatus;
import com.mukesh.internSetuBe.modules.internship.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.internship.mapper.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.application.entity.InternshipApplication;
import com.mukesh.internSetuBe.modules.application.repo.InternshipApplicationRepo;
import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutRequest;
import com.mukesh.internSetuBe.modules.teacher.dto.response.TeacherApplicationGetResponse;
import com.mukesh.internSetuBe.modules.teacher.dto.response.TeacherDashboardResponse;
import com.mukesh.internSetuBe.modules.internship.dto.response.TeacherInternshipGetResponse;
import com.mukesh.internSetuBe.modules.teacher.entity.Teacher;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.teacher.repo.TeacherRepo;
import com.mukesh.internSetuBe.modules.teacher.mapper.TeacherMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepo teacherRepo;
    private final InternshipPostingRepo internshipPostingRepo;
    private final InternshipApplicationRepo internshipApplicationRepo;

    private final UserService userService;

    private final TeacherMapper teacherMapper;
    private final InternshipMapper internshipMapper;

        public TeacherDashboardResponse getDashboardSummary() {
        Long userId = userService.getCurrentUserId();

        List<InternshipPosting> internships = internshipPostingRepo.findByTeacherIdAndStatus(userId, InternshipStatus.LIVE);
        List<InternshipApplication> applications = internshipApplicationRepo.findByTeacherUserId(userId);

        long approved = applications.stream().filter(a -> Boolean.TRUE.equals(a.getIsApproved())).count();
        long pendingReview = applications.stream()
            .filter(a -> !Boolean.TRUE.equals(a.getIsApproved()) && a.getStatus() == ApplicationStatus.APPLIED)
            .count();
        long rejected = applications.stream().filter(a -> a.getStatus() == ApplicationStatus.REJECTED).count();

        return new TeacherDashboardResponse(
            internships.size(),
            applications.size(),
            approved,
            pendingReview,
            rejected
        );
        }


    public void updateIdentity(TeacherIdentityPutRequest teacherIdentityPutRequest) {
        Long userId = userService.getCurrentUserId();

        Teacher teacher = teacherRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + userId));

        teacherMapper.updateTeacherFromTeacherIdentityPutRequest(teacherIdentityPutRequest, teacher);
        teacherRepo.save(teacher);
    }

    public List<TeacherInternshipGetResponse> getAllInternships() {
        Long userId = userService.getCurrentUserId();
        List<InternshipPosting> internshipPostings = internshipPostingRepo.findByTeacherIdAndStatus(userId, InternshipStatus.LIVE);
        return internshipMapper.toTeacherInternshipGetResponseList(internshipPostings);
    }

    public List<TeacherApplicationGetResponse> getAllApplications() {
        Long userId = userService.getCurrentUserId();
        List<InternshipApplication> applications = internshipApplicationRepo.findByTeacherUserId(userId);
        return internshipMapper.toTeacherApplicationGetResponseList(applications);
    }


    @Transactional
    public TeacherApplicationGetResponse approveApplication(Long id, String reviewNote) {
        Long userId = userService.getCurrentUserId();
        InternshipApplication application = internshipApplicationRepo.findByIdAndTeacherUserId(id, userId);
        application.setIsApproved(true);
        application.setReviewNote(reviewNote);
        application.setAppliedAt(LocalDateTime.now());
        return internshipMapper.toTeacherApplicationGetResponse(internshipApplicationRepo.save(application));
    }

    public TeacherApplicationGetResponse disapproveApplication(Long id, String reviewNote) {
        Long userId = userService.getCurrentUserId();
        InternshipApplication application = internshipApplicationRepo.findByIdAndTeacherUserId(id, userId);
        application.setIsApproved(false);
        application.setReviewNote(reviewNote);
        return internshipMapper.toTeacherApplicationGetResponse(internshipApplicationRepo.save(application));
    }
}
