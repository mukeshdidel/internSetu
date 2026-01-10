package com.mukesh.internSetuBe.modules.teacher.mapper;


import com.mukesh.internSetuBe.modules.teacher.entity.Teacher;
import com.mukesh.internSetuBe.modules.identity.dto.response.TeacherResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    // entity -> dto (Teacher -> TeacherResponse)
    TeacherResponse toTeacherResponse(Teacher teacher);
}
