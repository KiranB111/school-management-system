package com.example.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.school_management_system.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}
