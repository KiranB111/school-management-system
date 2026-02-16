package com.example.school_management_system.service;

import java.util.List;
import com.example.school_management_system.entity.Assignment;

public interface AssignmentService {

    Assignment save(Assignment assignment);

    List<Assignment> getAll();
}
