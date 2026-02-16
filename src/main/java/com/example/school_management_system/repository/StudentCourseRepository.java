package com.example.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.school_management_system.entity.StudentCourse;

public interface StudentCourseRepository
        extends JpaRepository<StudentCourse,Long> {
}
