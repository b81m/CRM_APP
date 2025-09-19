package ru.crm.CRM_APP.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ru.crm.CRM_APP.dto.teacher.request.TeacherRegistrationRequest;
import ru.crm.CRM_APP.services.TeacherServiceImpl;

@RestController
@RequestMapping("/api/add")
public class UserController {
    private final TeacherServiceImpl teacherService;

    public UserController(TeacherServiceImpl teacherRepo) {
        this.teacherService = teacherRepo;
    }

    @PostMapping("/teacher")
    public ResponseEntity<String> addTeacher(TeacherRegistrationRequest teacher, MultipartFile teacherImage) {
        try {
            teacherService.addTeacher(teacher, teacherImage);
            return ResponseEntity.ok("Teacher added");
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
