package com.mukesh.internSetuBe.modules.teacher.service;


import com.mukesh.internSetuBe.modules.employer.entity.InternshipPosting;
import com.mukesh.internSetuBe.modules.employer.enums.InternshipStatus;
import com.mukesh.internSetuBe.modules.employer.mapper.InternshipMapper;
import com.mukesh.internSetuBe.modules.employer.repo.InternshipPostingRepo;
import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutRequest;
import com.mukesh.internSetuBe.modules.teacher.dto.response.TeacherInternshipGetResponse;
import com.mukesh.internSetuBe.modules.teacher.entity.Teacher;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.teacher.repo.TeacherRepo;
import com.mukesh.internSetuBe.modules.teacher.mapper.TeacherMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepo teacherRepo;
    private final InternshipPostingRepo internshipPostingRepo;
    private final InternshipMapper internshipMapper;


    private final UserService userService;

    private final TeacherMapper teacherMapper;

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
}
