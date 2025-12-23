package com.mukesh.internSetuBe.services;


import com.mukesh.internSetuBe.dto.request.StudentIdentityUpdateReqDto;
import com.mukesh.internSetuBe.models.Skill;
import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.StudentSkill;
import com.mukesh.internSetuBe.models.User;
import com.mukesh.internSetuBe.projection.UserOnlyProjection;
import com.mukesh.internSetuBe.repository.SkillRepo;
import com.mukesh.internSetuBe.repository.StudentRepo;
import com.mukesh.internSetuBe.repository.StudentSkillRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.DuplicateMappingException;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipal;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final UserService userService;
    private final StudentRepo studentRepo;
    private final SkillRepo skillRepo;
    private final StudentSkillRepo studentSkillRepo;

    public void updateProfileIdentity(StudentIdentityUpdateReqDto studentIdentityUpdateReqDto){

        UserOnlyProjection user = userService.getCurrentUser(UserOnlyProjection.class);

        Student student = studentRepo.findByUserId(user.getId()).orElseThrow(() -> new EntityNotFoundException("student not found"));

        student.setPrn(studentIdentityUpdateReqDto.getPrn());
        student.setPhoneNumber(studentIdentityUpdateReqDto.getPhoneNumber());
        student.setGender(studentIdentityUpdateReqDto.getGender());
        student.setDateOfBirth(studentIdentityUpdateReqDto.getDateOfBirth());
        student.setGraduationYear(studentIdentityUpdateReqDto.getGraduationYear());
        student.setCourse(studentIdentityUpdateReqDto.getCourse());
        student.setBranch(studentIdentityUpdateReqDto.getBranch());
        student.setPanel(studentIdentityUpdateReqDto.getPanel());
        student.setResumeLink(studentIdentityUpdateReqDto.getResumeLink());
        Student updatedStudent = studentRepo.save(student);
    }
     public void addSkill(Long skillId) {
        User user = userService.getCurrentUser(User.class);
        studentSkillRepo.save(
                StudentSkill
                        .builder()
                        .skill(skillRepo.findById(skillId).orElseThrow(()-> new EntityNotFoundException("skill not found")))
                        .student(user.getStudentProfile())
                        .build()
        );
     }

     public void removeSkill(Long studentSkillId) {
         User user = userService.getCurrentUser(User.class);
         Optional<StudentSkill> studentSkill = studentSkillRepo.findById(studentSkillId);
         if(studentSkill.isEmpty()) {
            return;
         }

         if(!Objects.equals(studentSkill.get().getStudent().getId(), user.getStudentProfile().getId())) {
             return;
         }

         studentSkillRepo.deleteById(studentSkillId);
     }
}
