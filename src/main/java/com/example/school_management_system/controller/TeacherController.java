package com.example.school_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.school_management_system.entity.Teacher;
import com.example.school_management_system.service.TeacherService;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping
    public ResponseEntity<List<Teacher>> getAll(){

        return ResponseEntity.ok(
                teacherService.getAll());
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Teacher> create(
            @RequestBody Teacher teacher){

        return new ResponseEntity<>(
                teacherService.save(teacher),
                HttpStatus.CREATED);
    }

}
