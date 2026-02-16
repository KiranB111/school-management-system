package com.example.school_management_system.service;

import java.util.List;
import com.example.school_management_system.dto.StudentDto;
import com.example.school_management_system.entity.Student;

public interface StudentService {

    Student createStudent(StudentDto dto);

    List<Student> getAllStudents();

    Student updateStudent(Long id, StudentDto dto);

    void deleteStudent(Long id);

    Student getStudentById(Long id);
}
