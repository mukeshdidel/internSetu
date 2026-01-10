package com.mukesh.internSetuBe.modules.teacher.service;


import com.mukesh.internSetuBe.modules.teacher.dto.request.TeacherIdentityPutReqDto;
import com.mukesh.internSetuBe.modules.teacher.entity.Teacher;
import com.mukesh.internSetuBe.modules.identity.entity.User;
import com.mukesh.internSetuBe.modules.identity.service.UserService;
import com.mukesh.internSetuBe.modules.teacher.entity.TeacherRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepo teacherRepo;
    private final UserService userService;

    public void updateIdentity(TeacherIdentityPutReqDto teacherIdentityPutReqDto) {
        User user  = userService.getCurrentUser(User.class);
        Teacher teacher = user.getTeacherProfile();
        teacher.setEmployeeId(teacherIdentityPutReqDto.getEmployeeId());
        teacher.setDesignation(teacherIdentityPutReqDto.getDesignation());
        teacher.setDepartment(teacherIdentityPutReqDto.getDepartment());
        teacher.setQualification(teacherIdentityPutReqDto.getQualification());
        teacher.setSpecialization(teacherIdentityPutReqDto.getSpecialization());
        teacher.setPhoneNumber(teacherIdentityPutReqDto.getPhoneNumber());
        teacher.setCabinLocation(teacherIdentityPutReqDto.getCabinLocation());

        teacherRepo.save(teacher);

        return;
    }
}
