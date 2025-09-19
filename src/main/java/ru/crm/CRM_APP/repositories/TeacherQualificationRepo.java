package ru.crm.CRM_APP.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.crm.CRM_APP.entities.TeacherQualification;

@Repository
public interface TeacherQualificationRepo extends JpaRepository<TeacherQualification, Integer> {
}
