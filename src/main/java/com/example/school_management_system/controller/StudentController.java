package com.example.school_management_system.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.school_management_system.dto.StudentDto;
import com.example.school_management_system.entity.Student;
import com.example.school_management_system.service.StudentService;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){

        return ResponseEntity.ok(
                studentService.getAllStudents());
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @RequestBody StudentDto dto){

        return new ResponseEntity<>(
                studentService.createStudent(dto),
                HttpStatus.CREATED);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDto dto){

        return ResponseEntity.ok(
                studentService.updateStudent(id,dto));
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Long id){

        studentService.deleteStudent(id);

        return ResponseEntity.ok(
                "Deleted Successfully");
    }

}
