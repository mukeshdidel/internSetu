package com.mukesh.internSetuBe.projection;

import com.mukesh.internSetuBe.enums.Role;
import com.mukesh.internSetuBe.models.Employer;
import com.mukesh.internSetuBe.models.PlacementCell;
import com.mukesh.internSetuBe.models.Student;
import com.mukesh.internSetuBe.models.Teacher;

public interface UserProjection {
    Long getId();
    String getEmail();
    Role getRole();
    Boolean getIsActive();

    Student getStudentProfile();
    Teacher getTeacherProfile();
    PlacementCell getPlacementCellProfile();
    Employer getEmployerProfile();
}