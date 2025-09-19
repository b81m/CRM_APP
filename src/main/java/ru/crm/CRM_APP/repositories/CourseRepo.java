package ru.crm.CRM_APP.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.crm.CRM_APP.entities.Course;

@Repository
public interface CourseRepo extends JpaRepository<Course, Integer> {
}
