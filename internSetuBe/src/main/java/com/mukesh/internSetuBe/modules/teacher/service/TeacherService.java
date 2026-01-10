package com.mukesh.internSetuBe.modules.teacher.service;


import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutRequest;
import com.mukesh.internSetuBe.modules.teacher.entity.Teacher;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.teacher.entity.TeacherRepo;
import com.mukesh.internSetuBe.modules.teacher.mapper.TeacherMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepo teacherRepo;


    private final UserService userService;

    private final TeacherMapper teacherMapper;

    public void updateIdentity(TeacherIdentityPutRequest teacherIdentityPutRequest) {
        Long userId = userService.getCurrentUserId();

        Teacher teacher = teacherRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + userId));

        teacherMapper.updateTeacherFromTeacherIdentityPutRequest(teacherIdentityPutRequest, teacher);
        teacherRepo.save(teacher);
    }
}
