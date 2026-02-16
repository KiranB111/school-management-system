package com.example.school_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.school_management_system.entity.Course;
import com.example.school_management_system.service.CourseService;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;


    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping
    public ResponseEntity<List<Course>> getAll(){

        return ResponseEntity.ok(
                courseService.getAll());
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Course> create(
            @RequestBody Course course){

        return new ResponseEntity<>(
                courseService.save(course),
                HttpStatus.CREATED);
    }

}
