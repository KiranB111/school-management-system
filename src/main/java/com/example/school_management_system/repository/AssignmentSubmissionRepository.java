package com.example.school_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.school_management_system.entity.AssignmentSubmission;

public interface AssignmentSubmissionRepository
        extends JpaRepository<AssignmentSubmission,Long>{
}
