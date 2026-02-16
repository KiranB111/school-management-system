package com.example.school_management_system.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.school_management_system.entity.Teacher;
import com.example.school_management_system.repository.TeacherRepository;
import com.example.school_management_system.service.TeacherService;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;


    @Override
    public Teacher save(Teacher teacher) {

        return teacherRepository.save(teacher);
    }


    @Override
    public List<Teacher> getAll() {

        return teacherRepository.findAll();
    }
}
