package com.example.school_management_system.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.school_management_system.entity.Course;
import com.example.school_management_system.repository.CourseRepository;
import com.example.school_management_system.service.CourseService;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;


    @Override
    public Course save(Course course) {

        return courseRepository.save(course);
    }


    @Override
    public List<Course> getAll() {

        return courseRepository.findAll();
    }
}
