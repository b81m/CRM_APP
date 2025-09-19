package ru.crm.CRM_APP.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.crm.CRM_APP.entities.Teacher;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Long> {
}
