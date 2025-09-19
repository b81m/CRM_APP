package ru.crm.CRM_APP.dto.teacher.response;

import ru.crm.CRM_APP.entities.Course;

import java.util.List;

public record TeacherForMainPageResponse(
        String firstName,
        String LastName,
        List<Course> courses,
        byte[] teacherImage
) {
}
