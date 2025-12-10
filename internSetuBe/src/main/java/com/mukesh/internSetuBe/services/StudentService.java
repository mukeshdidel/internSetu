package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.StudentProfileUpdateReqDto;
import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.StudentRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipal;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final UserService userService;
    private final StudentRepo studentRepo;

    public void updateProfile(StudentProfileUpdateReqDto studentProfileUpdateReqDto){
        UserOnlyProjection user = (UserOnlyProjection) userService.getCurrentUser(UserPrincipal.class);

        Student student = studentRepo.findByUserId(user.getId()).orElseThrow(() -> new EntityNotFoundException("student not found"));

        student.setPrn(studentProfileUpdateReqDto.getPrn());
        student.setPhoneNumber(studentProfileUpdateReqDto.getPhoneNumber());
        student.setGender(studentProfileUpdateReqDto.getGender());
        student.setDateOfBirth(studentProfileUpdateReqDto.getDateOfBirth());
        student.setGraduationYear(studentProfileUpdateReqDto.getGraduationYear());
        student.setCourse(studentProfileUpdateReqDto.getCourse());
        student.setBranch(studentProfileUpdateReqDto.getBranch());
        student.setPanel(studentProfileUpdateReqDto.getPanel());
        student.setAbout(studentProfileUpdateReqDto.getAbout());
        student.setResumeLink(studentProfileUpdateReqDto.getResumeLink());

        Student updatedStudent = studentRepo.save(student);
    }
}
