package ru.crm.CRM_APP.dto.teacher.request;

public record TeacherRegistrationRequest(String username,
                                         String password,
                                         String firstName,
                                         String lastName
                                         ) {
}
