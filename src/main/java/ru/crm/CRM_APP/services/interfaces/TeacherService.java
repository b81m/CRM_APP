package ru.crm.CRM_APP.services.interfaces;

import org.springframework.web.multipart.MultipartFile;
import ru.crm.CRM_APP.dto.teacher.request.TeacherRegistrationRequest;

public interface TeacherService {
    void addTeacher(TeacherRegistrationRequest teacher, MultipartFile teacherImage);
}
