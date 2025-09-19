package ru.crm.CRM_APP.services;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.crm.CRM_APP.dto.teacher.request.TeacherRegistrationRequest;
import ru.crm.CRM_APP.entities.Teacher;
import ru.crm.CRM_APP.entities.User;
import ru.crm.CRM_APP.repositories.TeacherRepo;
import ru.crm.CRM_APP.services.interfaces.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {
    private final UserServiceImpl userService;
    private final TeacherRepo teacherRepo;

    public TeacherServiceImpl(UserServiceImpl userService, TeacherRepo teacherRepo) {
        this.userService = userService;
        this.teacherRepo = teacherRepo;
    }

    @Override
    @Transactional
    public void addTeacher(TeacherRegistrationRequest teacher, MultipartFile teacherImage) {
        User user = new User(teacher);
        userService.addUser(user);
        Teacher newTeacher = new Teacher(teacherImage, user);
        teacherRepo.save(newTeacher);
    }
}
