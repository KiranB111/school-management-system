package com.example.school_management_system.service;

import java.util.List;
import com.example.school_management_system.entity.Course;

public interface CourseService {

    Course save(Course course);

    List<Course> getAll();
}
