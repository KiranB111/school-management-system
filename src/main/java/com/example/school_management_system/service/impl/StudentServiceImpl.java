package com.example.school_management_system.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.school_management_system.dto.StudentDto;
import com.example.school_management_system.entity.Student;
import com.example.school_management_system.exception.ResourceNotFoundException;
import com.example.school_management_system.repository.StudentRepository;
import com.example.school_management_system.service.StudentService;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;


    @Override
    public Student createStudent(StudentDto dto) {

        Student student = new Student();

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        return studentRepository.save(student);
    }


    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }


    @Override
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found"));
    }


    @Override
    public Student updateStudent(Long id, StudentDto dto) {

        Student student = getStudentById(id);

        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        return studentRepository.save(student);
    }


    @Override
    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);
    }
}
