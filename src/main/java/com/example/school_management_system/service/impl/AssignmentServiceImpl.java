package com.example.school_management_system.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

import com.example.school_management_system.entity.Assignment;
import com.example.school_management_system.repository.AssignmentRepository;
import com.example.school_management_system.service.AssignmentService;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;


    @Override
    public Assignment save(Assignment assignment) {

        return assignmentRepository.save(assignment);
    }


    @Override
    public List<Assignment> getAll() {

        return assignmentRepository.findAll();
    }
}
