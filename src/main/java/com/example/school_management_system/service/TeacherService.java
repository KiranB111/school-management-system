package com.example.school_management_system.service;

import java.util.List;
import com.example.school_management_system.entity.Teacher;

public interface TeacherService {

    Teacher save(Teacher teacher);

    List<Teacher> getAll();

}
h